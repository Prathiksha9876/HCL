# Git Workflow Demonstration

Run these commands in a local clone of the HCL repository. The repository already has a remote named `origin`; do not run `git init` inside the assignment folder.

## 1. Check the repository

From the repository root:

```bash
git status
git remote -v
git branch
git log --oneline --all --decorate -10
```

If you do not have a local copy yet, clone it first:

```bash
git clone https://github.com/Prathiksha9876/HCL.git
cd HCL
```

## 2. Feature branch workflow

The application already supports searching by student ID. Use a feature branch to add an average-marks summary as a small enhancement.

Create a feature branch:

```bash
git switch -c feature/student-average
```

Open `Assignments/Assignment 3/code/StudentRecordApp.java` and make these two changes:

1. Add this getter inside the `Student` class:

```java
double getMarks() {
    return marks;
}
```

2. Immediately after the loop that displays all students, calculate and print the average:

```java
double averageMarks = students.stream()
        .mapToDouble(Student::getMarks)
        .average()
        .orElse(0.0);
System.out.printf("Average marks: %.2f%n", averageMarks);
```

Stage and commit the change:

```bash
git add "Assignments/Assignment 3/code/StudentRecordApp.java"
git commit -m "Add student average marks feature"
```

Merge the feature branch into main:

```bash
git switch main
git merge --no-ff feature/student-average -m "Merge student average feature"
git log --oneline --graph --all
```

## 3. Deliberately create and resolve a merge conflict

Start with a shared file on main:

```bash
git switch main
echo "Contact: student@example.com" > "Assignments/Assignment 3/git-conflict-demo.txt"
git add "Assignments/Assignment 3/git-conflict-demo.txt"
git commit -m "Add contact details"
```

Create the first branch and change the same line:

```bash
git switch -c feature/update-email
echo "Contact: student@gmail.com" > "Assignments/Assignment 3/git-conflict-demo.txt"
git add "Assignments/Assignment 3/git-conflict-demo.txt"
git commit -m "Update student email"
```

Return to main, create a second branch from main, and make a different change to that same line:

```bash
git switch main
git switch -c feature/update-contact
echo "Contact: student@outlook.com" > "Assignments/Assignment 3/git-conflict-demo.txt"
git add "Assignments/Assignment 3/git-conflict-demo.txt"
git commit -m "Change student contact"
```

Merge the first branch, then attempt to merge the second branch:

```bash
git switch main
git merge --no-ff feature/update-email
git merge --no-ff feature/update-contact
```

The second merge reports a content conflict because both branches changed the same line. Check the status and open the conflicted file:

```bash
git status
```

Git marks the conflicting section with lines similar to these:

```text
<<<<<<< HEAD
Contact: student@gmail.com
=======
Contact: student@outlook.com
>>>>>>> feature/update-contact
```

Resolve the conflict by editing the file and keeping the correct final value. For this demonstration, use:

```text
Contact: student@gmail.com (alternate: student@outlook.com)
```

Remove all conflict markers, then stage and complete the merge:

```bash
git add "Assignments/Assignment 3/git-conflict-demo.txt"
git commit -m "Resolve student contact merge conflict"
git status
git log --oneline --graph --all
```

### Conflict resolution explanation

The conflict occurred because both branches modified the same line after branching from the same base commit. Git could not choose which value to keep automatically. The file was edited manually to preserve both contact values, the conflict markers were removed, and the resolved file was staged and committed.

## 4. Check ignored files

From the repository root, create a temporary compiled-class file in the assignment folder and check whether Git ignores it:

```bash
cd "Assignments/Assignment 3"
git check-ignore -v sample.class
cd ../..
```

The assignment-level `.gitignore` contains the Java and Maven ignore patterns. Note that ignore rules do not remove files that are already tracked.

## 5. Push and pull

Push the merged main branch to GitHub:

```bash
git push origin main
```

Pull the latest main branch changes:

```bash
git pull origin main
```

If Git reports that the local branch has no upstream, use:

```bash
git push -u origin main
```

For a screenshot or terminal submission, capture the output of `git branch`, `git log --oneline --graph --all`, the merge-conflict message, the successful resolution commit, `git push`, and `git pull`.

## 6. Useful verification commands

```bash
git status
git branch -a
git log --oneline --graph --decorate --all
git remote -v
```

These commands help verify the working tree, branches, commit history, and remote connection.
