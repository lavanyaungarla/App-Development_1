# Git and GitHub Setup

Git tracks changes to files. GitHub hosts Git repositories so people can share code and review changes. Follow your team's access and branch rules; never commit secrets.

## Configure Git

Install Git from [git-scm.com](https://git-scm.com/) if it is not already available. Set the name and email that should appear on your commits:

```bash
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
```

Use the email and account settings approved by your organization. These values identify commits; they are not your GitHub password.

## Sign in to GitHub

1. Create or use the GitHub account approved for your internship.
2. Accept repository or organization invitations using that account.
3. Use the authentication method approved by your organization, such as a browser-based sign-in or SSH key.
4. Never put a password or personal access token in a Git remote URL, source file, or chat message.

## Useful commands

```bash
git status
git diff
git add README.md
git commit -m "docs: add onboarding notes"
```

`git status` shows changed files, `git diff` previews edits, `git add` stages selected changes, and `git commit` saves a local snapshot. Before pushing or opening a pull request, follow your team's branch and review workflow.

This repository is already hosted on GitHub. If you have cloned it, check that the remote points to the correct repository with `git remote -v`. Ask your mentor for access help instead of sharing credentials.
