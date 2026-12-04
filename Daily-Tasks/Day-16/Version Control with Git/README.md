# Day-16 — Version Control with Git

## Learning outcome
Use Git ignore rules, branches, merge conflict resolution, and commit history inspection in a Java Maven project.

## Practical objectives
1. Create a `.gitignore` for a Java Maven project.
2. Create two branches that edit the same line in `Main.java`, then resolve the merge conflict.
3. Inspect the commit history with `git log --oneline --graph`.

## Project structure
```text
code/
├── GitFundamentalsPractice.ps1
└── JavaMavenProject/
    ├── .gitignore
    ├── pom.xml
    └── src/
        └── main/
            └── java/
                └── Main.java
output/
└── output.txt
```

## 1. Java Maven project and .gitignore
The `JavaMavenProject` folder is a standard Maven project. Its `.gitignore` excludes generated build output such as `target/`, compiled `.class` files, IDE metadata, logs, temporary files, and local environment files.

Useful commands:
```bash
git check-ignore -v target/generated-file.txt
git status --short --ignored
```

- `git check-ignore -v` shows which ignore rule matches a file.
- `git status --short --ignored` displays tracked changes, untracked files, and ignored files. An ignored folder appears with the `!!` marker.

## 2. Create branches and resolve a merge conflict
The practice script creates two branches from the same starting commit:
- `feature/maven-welcome` changes the welcome message to `Welcome to Maven Project`.
- `feature/git-welcome` changes that same line to `Welcome to Git Practical`.

The first branch is merged into `main`. Merging the second branch then produces a content conflict because both branches changed the same line differently.

To resolve it, the script replaces the conflict markers with the agreed line:
```java
System.out.println("Welcome to Java with Maven and Git");
```

It then stages the resolved file and commits the merge resolution.

## 3. Inspect Git history
The script runs:
```bash
git log --oneline --graph --all
```

- `--oneline` shows each commit in a compact format.
- `--graph` draws the branch and merge structure.
- `--all` includes commits reachable from all local branches.

## Run the practical (Windows PowerShell)
Open PowerShell in the `code` folder and run:
```powershell
powershell -ExecutionPolicy Bypass -File .\GitFundamentalsPractice.ps1
```

The script creates an isolated practice repository in the Windows temporary directory. It does not modify the HCL repository or your existing project files. It also records the terminal session in `output/output.txt`, replacing the previous run's output.

## Output
See [output/output.txt](output/output.txt) for the terminal output from an actual Git run, including the ignored-file check, branch changes, merge conflict, resolution, commit graph, and final clean status.

## Key takeaways
- `.gitignore` prevents selected generated and local files from being included in normal Git staging.
- Branches let changes develop independently.
- A merge conflict occurs when Git cannot automatically combine competing changes.
- Resolve conflicts by editing the affected file, removing conflict markers, testing the result, staging it, and completing the merge.
- `git log --oneline --graph --all` makes branch and merge history easier to understand.
