# Assignment 3 — Git Fundamentals and Collaboration

This assignment demonstrates Git repository management, branching, merging, merge-conflict resolution, Java/Maven ignore rules, and remote collaboration using a Student Record Application.

## Project structure

- `code/StudentRecordApp.java` — A small Java student record application.
- `output/Output.txt` — Sample output from the application.
- `.gitignore` — Ignore rules suitable for Java and Maven projects.
- `GIT-WORKFLOW.md` — Step-by-step Git commands for branching, merging, conflict resolution, push, and pull.

## 1. Student Record Application

The application stores student ID, name, and marks. It displays all records and searches for a student by ID.

Run from the `code` directory:

```bash
javac StudentRecordApp.java
java StudentRecordApp
```

## 2. Feature branch and merge

Follow the **Feature branch workflow** section in [GIT-WORKFLOW.md](GIT-WORKFLOW.md). It creates a feature branch, adds a student-search feature, commits the change, and merges it into the main branch.

## 3. Deliberate merge conflict

Follow the **Merge conflict demonstration** section in [GIT-WORKFLOW.md](GIT-WORKFLOW.md). Two branches edit the same line in `git-conflict-demo.txt). Git reports a conflict when the second branch is merged. Resolve the conflict, stage the corrected file, and complete the merge commit.

The guide also explains how to inspect the conflict and verify the merge.

## 4. Java/Maven .gitignore

The `.gitignore` file excludes compiled classes, Maven build output, IDE metadata, logs, and operating-system files. Keep source code and project configuration under version control.

## 5. Remote collaboration

The workflow guide demonstrates checking the configured remote, pushing commits, and pulling the latest changes. Run these commands from the cloned repository root.

## Submission checklist

- [ ] Student Record Application source code and output
- [ ] Feature branch and merge shown in Git history
- [ ] Deliberate merge conflict and its resolution documented
- [ ] Java/Maven `.gitignore`
- [ ] Remote push and pull terminal output
- [ ] Repository URL and commit history

**Repository:** https://github.com/Prathiksha9876/HCL
