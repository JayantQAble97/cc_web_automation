# AI Playwright Code Review

This GitHub Actions workflow reviews pull-request changes using the OpenAI API and posts an advisory review comment on the pull request.

## Files

- `.github/workflows/ai-playwright-code-review.yml` — starts the review when a pull request is opened, reopened, marked ready for review, or updated with new commits.
- `.github/scripts/ai-playwright-code-review.mjs` — retrieves the pull-request diff and repository guidance, calls OpenAI, and posts the review comment.

## Required secret

Add this repository secret under **Settings → Secrets and variables → Actions**:

- `OPENAI_API_KEY` — create an API key at https://platform.openai.com/api-keys

The workflow currently uses `gpt-4.1-mini`. OpenAI API usage is billed separately from a ChatGPT subscription.

## Permissions

The workflow requests:
- `contents: read` to read `RULES.md` and `CLAUDE.md`.
- `pull-requests: write` and `issues: write` to post a pull-request conversation comment.

If repository or organization policy restricts workflow-token permissions, an administrator may need to allow these permissions.

## Important notes

- Pull requests from forks generally do not receive repository secrets, so this workflow will not have access to `OPENAI_API_KEY` for those events.
- The workflow uses `pull_request`, not `pull_request_target`, to avoid running privileged code in an untrusted pull-request context.
- The reviewer posts a comment only. It does not approve, merge, or modify code.
- The review is advisory; a human should validate findings.
- The workflow does not run Playwright tests. It reviews the diff and identifies testing gaps.
- Never print or commit API keys. Keep the key only in GitHub Actions secrets.
