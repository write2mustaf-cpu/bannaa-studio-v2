#!/usr/bin/env bash
#
# Applies the settings this repository expects: branch protection, secret scanning, least-privilege
# Actions, Dependabot alerts and private vulnerability reporting.
#
#   REPO=owner/name ./scripts/setup-repo-settings.sh
#
# The script is idempotent: running it twice leaves the same state. It needs a token with
# Administration write on the repository (a GitHub App token usually does not have it; a classic
# personal access token with the `repo` scope does).
set -uo pipefail

REPO="${REPO:?usage: REPO=owner/name $0}"
API="https://api.github.com/repos/${REPO}"
AUTH=(-H "Authorization: Bearer ${GITHUB_TOKEN:?GITHUB_TOKEN is not set}")
JSON=(-H "Accept: application/vnd.github+json" -H "X-GitHub-Api-Version: 2022-11-28")

step() { printf '\n\033[1m== %s\033[0m\n' "$1"; }
fail=0
run() {
  local what="$1"; shift
  if "$@" >/tmp/gh-out.json 2>/tmp/gh-err.txt; then
    printf '  ok    %s\n' "$what"
  else
    printf '  FAIL  %s\n' "$what"
    sed 's/^/        /' /tmp/gh-err.txt | head -3
    fail=1
  fi
}

step "Repository settings (merge policy, wiki off, secret scanning, push protection)"
run "merge policy + security_and_analysis" curl -sS -o /dev/null -w '' -X PATCH "${AUTH[@]}" "${JSON[@]}" "$API" --data-binary @- <<'JSON'
{
  "has_issues": true,
  "has_wiki": false,
  "has_projects": false,
  "allow_squash_merge": true,
  "allow_merge_commit": true,
  "allow_rebase_merge": false,
  "delete_branch_on_merge": true,
  "security_and_analysis": {
    "secret_scanning": { "status": "enabled" },
    "secret_scanning_push_protection": { "status": "enabled" }
  }
}
JSON

step "Dependabot alerts and automated security fixes"
run "vulnerability alerts" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/vulnerability-alerts"
run "automated security fixes" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/automated-security-fixes"

step "Private vulnerability reporting"
run "private vulnerability reporting" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/private-vulnerability-reporting"

step "Actions: least privilege by default"
run "workflow permissions = read, no PR approval" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/actions/permissions/workflow" --data-binary @- <<'JSON'
{ "default_workflow_permissions": "read", "can_approve_pull_request_reviews": false }
JSON

step "Branch protection on main"
run "main protection" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/branches/main/protection" --data-binary @- <<'JSON'
{
  "required_status_checks": {
    "strict": true,
    "contexts": ["build", "docs", "analyze (java-kotlin)"]
  },
  "enforce_admins": false,
  "required_pull_request_reviews": {
    "dismiss_stale_reviews": true,
    "require_code_owner_reviews": false,
    "required_approving_review_count": 1,
    "require_last_push_approval": true
  },
  "restrictions": null,
  "required_linear_history": false,
  "allow_force_pushes": false,
  "allow_deletions": false,
  "required_conversation_resolution": true,
  "block_creations": false,
  "lock_branch": false
}
JSON

step "Tag protection for v*"
run "tag protection v*" curl -sS -o /dev/null -X POST "${AUTH[@]}" "${JSON[@]}" "$API/tags/protection" --data-binary @- <<'JSON'
{ "pattern": "v*" }
JSON

step "Topics"
run "topics" curl -sS -o /dev/null -X PUT "${AUTH[@]}" "${JSON[@]}" "$API/topics" --data-binary @- <<'JSON'
{
  "names": [
    "android", "kotlin", "jetpack-compose", "material3", "material-you",
    "apk-builder", "design-tool", "offline-first", "no-webview", "arabic"
  ]
}
JSON

step "Result"
if [ "$fail" -eq 0 ]; then
  echo "  all settings applied"
else
  echo "  some steps failed - see the messages above (a missing permission is the usual cause)"
fi
exit "$fail"
