# GitHub Repository Setup and Push Guide

## Step 1: Create GitHub Repository

1. Go to [GitHub.com](https://github.com)
2. Click on the `+` icon in the top right corner
3. Select "New repository"
4. Fill in the details:
   - **Repository Name**: `2400030123-FSADENDSEMLAB`
   - **Description**: Hibernate HQL Project - FSAD End Semester Lab
   - **Visibility**: Public (or Private, based on preference)
   - Do NOT initialize with README, .gitignore, or license
5. Click "Create repository"

## Step 2: Add Remote Repository

After creating the repository on GitHub, run the following commands in your project directory:

```bash
cd d:\2400030123-fsad-end-sem-lab

# Add remote repository (replace USERNAME with your GitHub username)
git remote add origin https://github.com/USERNAME/2400030123-FSADENDSEMLAB.git

# Verify remote is added
git remote -v
```

Expected output:
```
origin  https://github.com/USERNAME/2400030123-FSADENDSEMLAB.git (fetch)
origin  https://github.com/USERNAME/2400030123-FSADENDSEMLAB.git (push)
```

## Step 3: Push to GitHub

```bash
# Rename branch to main (if needed)
git branch -M main

# Push to GitHub
git push -u origin main
```

## Step 4: Verify on GitHub

1. Go to your repository on GitHub
2. You should see all the project files
3. Verify that the following are present:
   - pom.xml
   - README.md
   - .gitignore
   - src/ directory with Java classes
   - src/main/resources/hibernate.cfg.xml

## Alternative: Using GitHub CLI

If you have GitHub CLI installed:

```bash
# Authenticate with GitHub
gh auth login

# Create repository directly
gh repo create 2400030123-FSADENDSEMLAB --public --source=. --remote=origin --push
```

## Authentication Methods

### Method 1: Personal Access Token (Recommended)
1. Go to GitHub → Settings → Developer settings → Personal access tokens
2. Generate new token with `repo` scope
3. Use token as password when pushing

### Method 2: SSH Key
1. Generate SSH key: `ssh-keygen -t rsa -b 4096`
2. Add public key to GitHub → Settings → SSH and GPG keys
3. Use SSH URL for remote: `git@github.com:USERNAME/2400030123-FSADENDSEMLAB.git`

### Method 3: GitHub Desktop
1. Download GitHub Desktop
2. Clone repository and add your local project
3. Commit and push through GUI

## Troubleshooting

### Authentication Failed
```bash
# Reset credentials cache
git config --global --unset credential.helper

# Try pushing again and enter credentials
git push -u origin main
```

### Branch Already Exists
```bash
# Force push (use with caution)
git push -u origin main --force
```

### Remote Already Exists
```bash
# Remove existing remote
git remote remove origin

# Add new remote
git remote add origin https://github.com/USERNAME/2400030123-FSADENDSEMLAB.git
```

## Subsequent Commits

After the initial push, use these commands for future changes:

```bash
# Check status
git status

# Stage changes
git add .

# Commit changes
git commit -m "Describe your changes"

# Push to GitHub
git push
```

## Repository Branches

Main branch: `main`

## Tagging Releases (Optional)

```bash
# Create a tag
git tag -a v1.0 -m "Version 1.0"

# Push tag to GitHub
git push origin v1.0

# Or push all tags
git push origin --tags
```

## Useful Git Commands

```bash
# View commit history
git log --oneline

# View remote branches
git branch -r

# Pull latest changes
git pull origin main

# Merge branches
git merge branch-name

# Create new branch
git checkout -b feature-branch
```

## CI/CD Setup (Optional)

Create `.github/workflows/build.yml` for automated builds:

```yaml
name: Build Project
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK
        uses: actions/setup-java@v2
        with:
          java-version: 11
      - name: Build with Maven
        run: mvn clean install
```

---

For more information, visit [GitHub Docs](https://docs.github.com)
