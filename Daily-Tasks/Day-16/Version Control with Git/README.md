# Day-16 — Version Control with Git

## Learning outcome
Track source-code changes, collaborate safely, and maintain a recoverable project history.

## Topics covered
- **Repository:** A repository stores project files and their version history. \`git init\` creates a local repository; \`git clone\` copies an existing repository.
- **Working tree and staging area:** The working tree contains edited files. The staging area contains changes selected for the next commit.
- **Commit:** A commit records a snapshot in history.
- **Basic commands:** \`git add\` stages changes; \`git commit\` records them; \`git push\` sends local commits to a remote; \`git pull\` fetches and integrates remote changes.
- **.gitignore:** Excludes generated files, build folders, IDE settings, and local secrets from version control.
- **Branches:** Allow work to proceed independently. Merge combines histories; rebase replays commits on a new base and rewrites commit identities.
- **Merge conflicts:** Inspect conflict markers, decide the intended result, test, then stage and commit.
- **SSH authentication:** Uses a key pair. Keep the private key private and add only the public key to the hosting service.

## Instructor demonstration
\`\`\`bash
git init student-app
cd student-app
echo "# Student App" > README.md
git add README.md
git commit -m "Add project README"
git switch -c feature/profile
echo "Student profile feature" > profile.txt
git add profile.txt
git commit -m "Add profile feature"
git switch main
git merge feature/profile
git remote add origin <repository-url>
git push -u origin main
\`\`\`

## Practical files
- \`code/GitFundamentalsPractice.ps1\` — PowerShell practice script for Windows. It creates a separate practice repository, demonstrates commits and branches, creates and resolves a merge conflict, and displays the commit graph.
- \`code/JavaMaven.gitignore\` — Ignore rules suitable for a Java/Maven project.
- \`output/output.txt\` — Practical stages, conflict example, and verification commands.

## Run the practice script
Open PowerShell or the VS Code terminal and run:

\`\`\`powershell
cd "Daily-Tasks/Day-16/Version Control with Git/code"
powershell -ExecutionPolicy Bypass -File .\\GitFundamentalsPractice.ps1
\`\`\`

The script creates a uniquely named practice repository in your Windows temporary folder. It does not modify your HCL repository.

## Student lab exercises
1. Create a \`.gitignore\` for a Java Maven project.
2. Make two branches edit the same line and resolve the conflict.
3. Use \`git log --oneline --graph\` to inspect the history.

## Quick knowledge check
1. What is the difference between the working tree and staging area?
2. When would you use a branch?
3. How does merge differ from rebase?
4. Why must secrets never be committed?

## Useful commands
\`\`\`bash
git status
git branch
git log --oneline --graph --all
git remote -v
git push
git pull
\`\`\`

**Note:** The PowerShell script demonstrates the local Git workflow in an isolated practice repository. To push or pull the HCL project itself, use the configured \`origin\` remote from the HCL repository root.
