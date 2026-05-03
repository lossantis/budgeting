# Budgeting Project

## Configure open api key
### On MacOS
```bash
echo 'export OPENAI_API_KEY=sk-xxxx' >> ~/.zshrc
source ~/.zshrc
```

### On Windows
```powershell
[System.Environment]::SetEnvironmentVariable("OPENAI_API_KEY","sk-xxxx","User")
```

- Restart the IntelliJ

## Setup

After cloning the project, run:

```bash
./scripts/setup.sh