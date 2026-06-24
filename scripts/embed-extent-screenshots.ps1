param(
    [Parameter(Mandatory = $true)]
    [string]$ReportHtmlPath,
    [string]$ReportRoot = ""
)

function Find-ScreenshotsDirectory {
    param([string]$Root)

    if ([string]::IsNullOrWhiteSpace($Root) -or -not (Test-Path $Root)) {
        return $null
    }

    $direct = Join-Path $Root "screenshots"
    if (Test-Path $direct) {
        return (Resolve-Path $direct).Path
    }

    $found = Get-ChildItem -Path $Root -Recurse -Directory -Filter "screenshots" -ErrorAction SilentlyContinue |
        Where-Object { @(Get-ChildItem $_.FullName -File -Filter "*.png" -ErrorAction SilentlyContinue).Count -gt 0 } |
        Select-Object -First 1

    if ($found) {
        return $found.FullName
    }

    return $null
}

function Get-ImageDataUri {
    param([string]$ImagePath)

    if (-not (Test-Path $ImagePath)) {
        return $null
    }

    $bytes = [System.IO.File]::ReadAllBytes($ImagePath)
    if ($bytes.Length -eq 0) {
        return $null
    }

    $base64 = [Convert]::ToBase64String($bytes)
    return "data:image/png;base64,$base64"
}

if (-not (Test-Path $ReportHtmlPath)) {
    Write-Warning "Extent report not found: $ReportHtmlPath"
    return @{ Success = $false; EmbeddedCount = 0; MissingCount = 0 }
}

if ([string]::IsNullOrWhiteSpace($ReportRoot)) {
    $ReportRoot = Split-Path $ReportHtmlPath -Parent
}

$html = [System.IO.File]::ReadAllText($ReportHtmlPath)
$screenshotsDir = Find-ScreenshotsDirectory -Root $ReportRoot

$imagePattern = '(?<attr>src|data-featherlight)\s*=\s*(?<quote>[''"])(?<path>\./screenshots/[^''"]+\.png)\k<quote>'
$matches = [regex]::Matches($html, $imagePattern, [System.Text.RegularExpressions.RegexOptions]::IgnoreCase)

if ($matches.Count -eq 0) {
    Write-Host "No external screenshot references found in Extent report"
    return @{ Success = $true; EmbeddedCount = 0; MissingCount = 0 }
}

$embeddedCount = 0
$missingCount = 0
$processedFiles = @{}

foreach ($match in $matches) {
    $relativePath = $match.Groups["path"].Value
    if ($processedFiles.ContainsKey($relativePath)) {
        continue
    }

    $fileName = [System.IO.Path]::GetFileName($relativePath)
    $imagePath = $null

    if ($screenshotsDir) {
        $candidate = Join-Path $screenshotsDir $fileName
        if (Test-Path $candidate) {
            $imagePath = $candidate
        }
    }

    if (-not $imagePath -and $ReportRoot) {
        $candidate = Join-Path $ReportRoot $relativePath.Replace("./", "").Replace("/", [System.IO.Path]::DirectorySeparatorChar)
        if (Test-Path $candidate) {
            $imagePath = $candidate
        }
    }

    if (-not $imagePath) {
        $found = Get-ChildItem -Path $ReportRoot -Recurse -Filter $fileName -File -ErrorAction SilentlyContinue |
            Select-Object -First 1
        if ($found) {
            $imagePath = $found.FullName
        }
    }

    if (-not $imagePath) {
        Write-Warning "Screenshot file missing for report reference: $relativePath"
        $missingCount++
        $processedFiles[$relativePath] = $false
        continue
    }

    $dataUri = Get-ImageDataUri -ImagePath $imagePath
    if (-not $dataUri) {
        Write-Warning "Could not read screenshot bytes: $imagePath"
        $missingCount++
        $processedFiles[$relativePath] = $false
        continue
    }

    $escapedPath = [regex]::Escape($relativePath)
    $html = [regex]::Replace(
        $html,
        "(?<attr>src|data-featherlight)\s*=\s*(?<quote>[''""])$escapedPath\k<quote>",
        '${attr}=${quote}' + $dataUri + '${quote}',
        [System.Text.RegularExpressions.RegexOptions]::IgnoreCase
    )

    $embeddedCount++
    $processedFiles[$relativePath] = $true
    Write-Host "Embedded screenshot: $fileName"
}

if ($embeddedCount -gt 0) {
    [System.IO.File]::WriteAllText($ReportHtmlPath, $html)
    Write-Host "Updated Extent report with $embeddedCount embedded screenshot(s)"
}

if ($missingCount -gt 0) {
    Write-Warning "$missingCount screenshot reference(s) could not be embedded"
}

return @{
    Success = $true
    EmbeddedCount = $embeddedCount
    MissingCount = $missingCount
}
