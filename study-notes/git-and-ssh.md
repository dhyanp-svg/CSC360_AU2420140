# Git and SSH

Git records changes locally as commits. A remote such as GitHub stores a shared copy that can be pushed to and pulled from.

## Everyday workflow

```bash
git status
git add <files>
git commit -m "Describe the change"
git push
```

SSH uses a private key on the computer and a matching public key registered with GitHub. Once configured, it authenticates Git operations without repeatedly entering a password. Keep the private key secret; the public key is safe to share with the service.
