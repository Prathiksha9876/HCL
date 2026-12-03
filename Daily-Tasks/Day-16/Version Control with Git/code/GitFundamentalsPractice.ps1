$ErrorActionPreference = "Stop"

function Invoke-Git {
    param([string[]]$GitArgs)
    & git @GitArgs
    if ($LASTEXITCODE -ne 0) {
        throw "Git command failed: git $($GitArgs -join ' ')"
    }
}

$practicePath = Join-Path $env:TEMP ("Day16-Git-Practice-" + (Get-Date -Format "yyyyMMdd-HHmmss"))
New-Item -ItemType Directory -Path $practicePath | Out-Null
Push-Location $practicePath

try {
    Write-Host "Practice repository: $practicePath"
    Write-Host ""
    Write-Host "=== 1. Initialize repository ==="
    Invoke-Git @("init", "-b", "main")
    Invoke-Git @("config", "user.name", "Git Practice Student")
    Invoke-Git @("config", "user.email", "student@example.com")

    Set-Content -Path "README.md" -Value "# Student App"
    Invoke-Git @("add", "README.md")
    Invoke-Git @("commit", "-m", "Add project README")

    Write-Host ""
    Write-Host "=== 2. Create and merge a feature branch ==="
    Invoke-Git @("switch", "-c", "feature/profile")
    Set-Content -Path "profile.txt" -Value "Student profile feature"
    Invoke-Git @("add", "profile.txt")
    Invoke-Git @("commit", "-m", "Add profile feature")
    Invoke-Git @("switch", "main")
    Invoke-Git @("merge", "--no-ff", "feature/profile", "-m", "Merge profile feature")

    Write-Host ""
    Write-Host "=== 3. Prepare a Java/Maven .gitignore ==="
    @("target/", "*.class", ".idea/", ".vscode/", "*.log", ".env") |
        Set-Content -Path ".gitignore"
    Invoke-Git @("add", ".gitignore")
    Invoke-Git @("commit", "-m", "Add Java Maven ignore rules")

    Write-Host ""
    Write-Host "=== 4. Create a deliberate merge conflict ==="
    Set-Content -Path "contact.txt" -Value "Contact: student@example.com"
    Invoke-Git @("add", "contact.txt")
    Invoke-Git @("commit", "-m", "Add initial contact")

    Invoke-Git @("switch", "-c", "feature/update-email")
    Set-Content -Path "contact.txt" -Value "Contact: student@gmail.com"
    Invoke-Git @("add", "contact.txt")
    Invoke-Git @("commit", "-m", "Update contact on first branch")

    Invoke-Git @("switch", "main")
    Invoke-Git @("switch", "-c", "feature/update-contact")
    Set-Content -Path "contact.txt" -Value "Contact: student@outlook.com"
    Invoke-Git @("add", "contact.txt")
    Invoke-Git @("commit", "-m", "Update contact on second branch")

    Invoke-Git @("switch", "main")
    Invoke-Git @("merge", "--no-ff", "feature/update-email", "-m", "Merge first contact update")

    Write-Host ""
    Write-Host "The next merge is expected to stop with a conflict."
    & git merge --no-ff feature/update-contact
    if ($LASTEXITCODE -eq 0) {
        throw "Expected a merge conflict, but Git merged without a conflict."
    }

    Write-Host ""
    Write-Host "Conflict status:"
    & git status

    Write-Host ""
    Write-Host "Resolving conflict by preserving both contact values..."
    Set-Content -Path "contact.txt" -Value "Contact: student@gmail.com (alternate: student@outlook.com)"
    Invoke-Git @("add", "contact.txt")
    Invoke-Git @("commit", "-m", "Resolve contact merge conflict")

    Write-Host ""
    Write-Host "=== 5. Inspect commit history ==="
    Invoke-Git @("log", "--oneline", "--graph", "--all")
    Write-Host ""
    Write-Host "=== 6. Final repository status ==="
    Invoke-Git @("status")
    Write-Host ""
    Write-Host "Practice completed. The isolated repository is saved at:"
    Write-Host $practicePath
}
finally {
    Pop-Location
}
