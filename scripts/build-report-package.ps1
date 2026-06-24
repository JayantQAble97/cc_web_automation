param(
    [Parameter(Mandatory = $true)]
    [string]$ReportRoot,
    [Parameter(Mandatory = $true)]
    [string]$ZipPath,
    [bool]$IncludeScreenshots = $true
)

function Find-Directory {
    param(
        [string]$Root,
        [string]$Name
    )

    $direct = Join-Path $Root $Name
    if (Test-Path $direct) {
        return (Resolve-Path $direct).Path
    }

    $found = Get-ChildItem -Path $Root -Recurse -Directory -Filter $Name -ErrorAction SilentlyContinue |
        Select-Object -First 1
    if ($found) {
        return $found.FullName
    }
    return $null
}

if (-not (Test-Path $ReportRoot)) {
    Write-Warning "Report root not found: $ReportRoot"
    return @{ Success = $false; ScreenshotCount = 0; LogCount = 0; FileCount = 0 }
}

$staging = Join-Path ([System.IO.Path]::GetTempPath()) ("report-package-" + [guid]::NewGuid().ToString("N"))
if (Test-Path $staging) {
    Remove-Item $staging -Recurse -Force -ErrorAction SilentlyContinue
}
New-Item -ItemType Directory -Path $staging -Force | Out-Null

try {
    $embedScript = Join-Path (Split-Path $PSCommandPath -Parent) "embed-extent-screenshots.ps1"
    $embeddedCount = 0
    $missingEmbedCount = 0

    $extent = Join-Path $ReportRoot "ExtentReport.html"
    if ((Test-Path $extent) -and (Test-Path $embedScript)) {
        $embedResult = & $embedScript -ReportHtmlPath $extent -ReportRoot $ReportRoot
        if ($embedResult) {
            $embeddedCount = [int]$embedResult.EmbeddedCount
            $missingEmbedCount = [int]$embedResult.MissingCount
            Write-Host "Embedded $embeddedCount screenshot(s) into source ExtentReport.html (missing: $missingEmbedCount)"
        }
    } elseif (Test-Path $extent) {
        Write-Warning "embed-extent-screenshots.ps1 not found - ExtentReport may show broken screenshot links"
    }

    if (Test-Path $extent) {
        Copy-Item $extent -Destination $staging -Force
    }

    Get-ChildItem -Path $ReportRoot -File -ErrorAction SilentlyContinue |
        Where-Object { $_.Name -match '^(cucumber.*\.(json|xml)|pipeline-status\.txt|execution-summary\.txt)$' } |
        ForEach-Object { Copy-Item $_.FullName -Destination $staging -Force }

    $logCount = 0
    $logsDir = Find-Directory -Root $ReportRoot -Name "logs"
    if ($logsDir) {
        $stagingLogs = Join-Path $staging "logs"
        Copy-Item $logsDir -Destination $stagingLogs -Recurse -Force
        $logCount = @(Get-ChildItem $stagingLogs -Recurse -File -ErrorAction SilentlyContinue).Count
        Write-Host "Included $logCount log file(s)"
    }

    $screenshotCount = 0
    $stagingScreenshots = Join-Path $staging "screenshots"
    if ($IncludeScreenshots) {
        $screenshotsDir = Find-Directory -Root $ReportRoot -Name "screenshots"
        if ($screenshotsDir) {
            Copy-Item $screenshotsDir -Destination $stagingScreenshots -Recurse -Force
            $screenshotCount = @(Get-ChildItem $stagingScreenshots -Recurse -File -ErrorAction SilentlyContinue).Count
            Write-Host "Included $screenshotCount failure screenshot(s) from screenshots folder"
        } else {
            $pngFiles = @(Get-ChildItem -Path $ReportRoot -Recurse -File -Filter "*.png" -ErrorAction SilentlyContinue)
            if ($pngFiles.Count -gt 0) {
                New-Item -ItemType Directory -Path $stagingScreenshots -Force | Out-Null
                foreach ($png in $pngFiles) {
                    Copy-Item $png.FullName -Destination (Join-Path $stagingScreenshots $png.Name) -Force
                }
                $screenshotCount = $pngFiles.Count
                Write-Host "Included $screenshotCount failure screenshot(s) discovered under report root"
            } else {
                Write-Warning "No screenshots folder or PNG files found under $ReportRoot"
            }
        }
    }

    $fileCount = @(Get-ChildItem $staging -Recurse -File -ErrorAction SilentlyContinue).Count
    if ($fileCount -eq 0) {
        Write-Warning "No files staged for report package"
        return @{ Success = $false; ScreenshotCount = 0; LogCount = $logCount; FileCount = 0 }
    }

    $zipDirectory = Split-Path $ZipPath -Parent
    if ($zipDirectory -and -not (Test-Path $zipDirectory)) {
        New-Item -ItemType Directory -Path $zipDirectory -Force | Out-Null
    }
    if (Test-Path $ZipPath) {
        Remove-Item $ZipPath -Force -ErrorAction SilentlyContinue
    }

    Add-Type -AssemblyName System.IO.Compression.FileSystem
    [System.IO.Compression.ZipFile]::CreateFromDirectory($staging, $ZipPath)

    return @{
        Success = $true
        ScreenshotCount = $screenshotCount
        EmbeddedCount = $embeddedCount
        MissingEmbedCount = $missingEmbedCount
        LogCount = $logCount
        FileCount = $fileCount
    }
}
finally {
    if (Test-Path $staging) {
        Remove-Item $staging -Recurse -Force -ErrorAction SilentlyContinue
    }
}
