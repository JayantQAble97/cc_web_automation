param(
    [string]$JsonPath = "target/cucumber-reports/cucumber.json",
    [string]$OutputXmlPath = "target/cucumber-reports/cucumber-summary.xml"
)

function Get-ScenarioStatus {
    param($Steps)

    $status = "passed"
    $hasExecutedStep = $false
    foreach ($step in $Steps) {
        if ($null -eq $step.result) { continue }
        if ($step.result.status -eq "failed") { return "failed" }
        if ($step.result.status -eq "passed") { $hasExecutedStep = $true }
        if ($step.result.status -eq "skipped") { $status = "skipped" }
    }
    if (-not $hasExecutedStep -and $status -eq "skipped") {
        return "skipped"
    }
    return $status
}

function Test-CucumberRunExecuted {
    param($Features)

    foreach ($feature in $Features) {
        foreach ($element in $feature.elements) {
            if ($element.type -ne "scenario") { continue }
            foreach ($step in $element.steps) {
                if ($null -ne $step.result -and ($step.result.status -eq "passed" -or $step.result.status -eq "failed")) {
                    return $true
                }
            }
        }
    }
    return $false
}

function Escape-Xml {
    param([string]$Value)
    if ([string]::IsNullOrEmpty($Value)) { return "" }
    return [System.Security.SecurityElement]::Escape($Value)
}

if (-not (Test-Path $JsonPath)) {
    Write-Warning "Cucumber JSON not found at $JsonPath"
    Write-Host "##vso[task.setvariable variable=TOTAL_TESTS;isOutput=true]0"
    Write-Host "##vso[task.setvariable variable=PASSED_TESTS;isOutput=true]0"
    Write-Host "##vso[task.setvariable variable=FAILED_TESTS;isOutput=true]0"
    Write-Host "##vso[task.setvariable variable=SKIPPED_TESTS;isOutput=true]0"
    exit 0
}

$json = Get-Content $JsonPath -Raw | ConvertFrom-Json
$scenarioResults = [ordered]@{}
$rawEntries = 0

foreach ($feature in $json) {
    $uri = $feature.uri
    foreach ($element in $feature.elements) {
        if ($element.type -ne "scenario") { continue }

        $rawEntries++
        # Stable key across TestNG retries (uri + line + name). Last occurrence = final outcome.
        $key = "$uri#$($element.line)#$($element.name)"
        $status = Get-ScenarioStatus -Steps $element.steps
        $scenarioResults[$key] = @{
            Name = $element.name
            ClassName = $feature.name
            Status = $status
        }
    }
}

$totalTests = $scenarioResults.Count
$passedTests = ($scenarioResults.Values | Where-Object { $_.Status -eq "passed" }).Count
$failedTests = ($scenarioResults.Values | Where-Object { $_.Status -eq "failed" }).Count
$skippedTests = ($scenarioResults.Values | Where-Object { $_.Status -eq "skipped" }).Count

if (-not (Test-CucumberRunExecuted -Features $json)) {
    Write-Warning "No scenarios were actually executed (Maven likely failed before tests ran). Reporting 0 counts instead of $skippedTests skipped placeholders."
    $totalTests = 0
    $passedTests = 0
    $failedTests = 0
    $skippedTests = 0
    Write-Host "##vso[task.setvariable variable=TESTS_NOT_EXECUTED;isOutput=true]true"
} else {
    Write-Host "##vso[task.setvariable variable=TESTS_NOT_EXECUTED;isOutput=true]false"
}

Write-Host "Raw JSON scenario entries : $rawEntries"
Write-Host "Unique scenarios          : $totalTests"
Write-Host "Passed                    : $passedTests"
Write-Host "Failed                    : $failedTests"
Write-Host "Skipped                   : $skippedTests"

if ($rawEntries -gt $totalTests) {
    Write-Host "Deduplicated $($rawEntries - $totalTests) retry attempt(s) from test counts (unique scenarios only)."
}

$xml = New-Object System.Text.StringBuilder
[void]$xml.Append('<?xml version="1.0" encoding="UTF-8"?>')
[void]$xml.Append("<testsuites>")
[void]$xml.Append("<testsuite name=`"Cucumber`" tests=`"$totalTests`" failures=`"$failedTests`" errors=`"0`" skipped=`"$skippedTests`">")

foreach ($entry in $scenarioResults.GetEnumerator()) {
    $name = Escape-Xml $entry.Value.Name
    $className = Escape-Xml $entry.Value.ClassName
    if ($entry.Value.Status -eq "failed") {
        [void]$xml.Append("<testcase classname=`"$className`" name=`"$name`"><failure message=`"Scenario failed`"/></testcase>")
    }
    elseif ($entry.Value.Status -eq "skipped") {
        [void]$xml.Append("<testcase classname=`"$className`" name=`"$name`"><skipped/></testcase>")
    }
    else {
        [void]$xml.Append("<testcase classname=`"$className`" name=`"$name`"/>")
    }
}

[void]$xml.Append("</testsuite></testsuites>")
$xmlDirectory = Split-Path $OutputXmlPath -Parent
if (-not (Test-Path $xmlDirectory)) {
    New-Item -ItemType Directory -Path $xmlDirectory -Force | Out-Null
}
Set-Content -Path $OutputXmlPath -Value $xml.ToString() -Encoding UTF8
Write-Host "Wrote deduplicated JUnit summary to $OutputXmlPath"

Write-Host "##vso[task.setvariable variable=TOTAL_TESTS;isOutput=true]$totalTests"
Write-Host "##vso[task.setvariable variable=PASSED_TESTS;isOutput=true]$passedTests"
Write-Host "##vso[task.setvariable variable=FAILED_TESTS;isOutput=true]$failedTests"
Write-Host "##vso[task.setvariable variable=SKIPPED_TESTS;isOutput=true]$skippedTests"
