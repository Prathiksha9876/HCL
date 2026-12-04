$ErrorActionPreference = "Continue"

function Invoke-Git {
    param([string[]]$GitArgs)
    & git @GitArgs
    if ($LASTEXITCODE -ne 0) {
        throw "Git command failed: git $($GitArgs -join ' ')"
    }
}

$taskRoot = Split-Path -Parent $PSScriptRoot
$outputPath = Join-Path $taskRoot "output\output.txt"
$outputDirectory = Split-Path -Parent $outputPath
New-Item -ItemType Directory -Path $outputDirectory -Force | Out-Null

Start-Transcript -Path $outputPath -Force | Out-Null

$practicePath = Join-Path $env:TEMP ("Day16-Git-Practice-" + (Get-Date -Format "yyyyMMdd-HHmmss"))
$projectSource = Join-Path $PSScriptRoot "JavaMavenProject"
New-Item -ItemType Directory -Path $practicePath -Force | Out-Null
Copy-Item -Path (Join-Path $projectSource "*") -Destination $practicePath -Recurse -Force
Push-Location $practicePath

try {
    Write-Host "Practice repository: $practicePath"
    Write-Host ""

    Write-Host "=== 1. Initialize repository and verify .gitignore ==="
    Invoke-Git @("init", "-b", "main")
    Invoke-Git @("config", "user.name", "Git Practice Student")
    Invoke-Git @("config", "user.email", "student@example.com")

    New-Item -ItemType Directory -Path "target" -Force | Out-Null
    Set-Content -Path "target\generated-file.txt" -Value "Generated Maven build file"
    Invoke-Git @("check-ignore", "-v", "target/generated-file.txt")
    Write-Host ""
    Write-Host "Git status including ignored files:"
    Invoke-Git @("status", "--short", "--ignored")

    Invoke-Git @("add", ".gitignore", "pom.xml", "src/main/java/Main.java")
    Invoke-Git @("commit", "-m", "Create Java Maven project with ignore rules")

    Write-Host ""
    Write-Host "=== 2. Create first branch and edit Main.java ==="
    Invoke-Git @("switch", "-c", "feature/maven-welcome")
    $mainFile = "src/main/java/Main.java"
    $source = Get-Content -Path $mainFile -Raw
    $source = $source.Replace("Welcome to Java", "Welcome to Maven Project")
    [System.IO.File]::WriteAllText($mainFile, $source, [System.Text.UTF8Encoding]::new($false))
    Invoke-Git @("diff", "--", $mainFile)
    Invoke-Git @("add", $mainFile)
    Invoke-Git @("commit", "-m", "Update welcome message for Maven branch")

    Write-Host ""
    Write-Host "=== 3. Create second branch from main and edit the same line ==="
    Invoke-Git @("switch", "main")
    Invoke-Git @("switch", "-c", "feature/git-welcome")
    $source = Get-Content -Path $mainFile -Raw
    $source = $source.Replace("Welcome to Java", "Welcome to Git Practical")
    Set-Content -Path $mainFile -Value $source
    Invoke-Git @("diff", "--", $mainFile)
    Invoke-Git @("add", $mainFile)
    Invoke-Git @("commit", "-m", "Update welcome message for Git branch")

    Write-Host ""
    Write-Host "Branches before merge:"
    Invoke-Git @("branch")

    Write-Host ""
    Write-Host "=== 4. Merge first branch into main ==="
    Invoke-Git @("switch", "main")
    Invoke-Git @("merge", "--no-ff", "feature/maven-welcome", "-m", "Merge Maven welcome branch")

    Write-Host ""
    Write-Host "=== 5. Merge second branch and reproduce conflict ==="
    & git merge --no-ff feature/git-welcome -m "Merge Git welcome branch"
    $mergeExitCode = $LASTEXITCODE
    Write-Host "Merge exit code: $mergeExitCode (1 means a conflict stopped the merge)"
    if ($mergeExitCode -eq 0) {
        throw "Expected a merge conflict, but Git merged without a conflict."
    }

    Write-Host ""
    Write-Host "Conflict status:"
    Invoke-Git @("status", "--short")
    Write-Host ""
    Write-Host "Conflict markers in Main.java:"
    Get-Content -Path $mainFile

    Write-Host ""
    Write-Host "=== 6. Resolve the conflict ==="
    $resolvedSource = @'
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Java with Maven and Git");
    }
}
'@
    [System.IO.File]::WriteAllText($mainFile, $resolvedSource + "`r`n", [System.Text.UTF8Encoding]::new($false))
    Invoke-Git @("add", $mainFile)
    Invoke-Git @("commit", "-m", "Resolve welcome message merge conflict")

    Write-Host ""
    Write-Host "Resolved Java source:"
    Get-Content -Path $mainFile

    Write-Host ""
    Write-Host "=== 7. Inspect commit history ==="
    Invoke-Git @("log", "--oneline", "--graph", "--all")

    Write-Host ""
    Write-Host "=== 8. Final repository status ==="
    Invoke-Git @("status")
    Write-Host ""
    Write-Host "Practice completed."
}
finally {
    Pop-Location
    Stop-Transcript | Out-Null
}
