Fix the Android project at /tmp/swiss-digital-counsel so the failing quality-fix-1 step passes.

Use these orchestrator instructions: /home/codex-agent/codex-app-agent/AGENTS.md
Screen spec: /home/codex-agent/codex-app-agent/screens-service.md
Do not push to GitHub, do not update Asana, and do not send Slack.

Recent failure log:
```text
=== QUALITY CHECK: /tmp/swiss-digital-counsel ===

WARN: Only 1 commit(s) — final implementation commit may not exist yet
  OK: Repository: 10 entries
  PLACEHOLDER-LIKE: app/src/main/res/drawable/service_4.jpg (colors=240, entropy=0.946881)
  PLACEHOLDER-LIKE: app/src/main/res/drawable/service_5.jpg (colors=67409, entropy=0.670209)
  OK: 9 images
  OK: All images valid
FAIL: 2 placeholder-like drawable image(s); use real photos or filesystem-backed imagegen output, not local generated placeholders
  OK: No empty onClick
  OK: No obvious no-op onClick handlers
  OK: icon.png (942875B)
  OK: Application class ServiceApplication exists
  OK: HomeScreen.kt: 370 lines
  OK: No project-local agent instruction files
  OK: dynamicColor not enabled
  OK: Google Fonts dependency found
FAIL: font_certs.xml missing
  OK: HorizontalPager used
  OK: No drawable resources detected in AsyncImage lines

=== RESULT: 2 error(s) ===
FIX ALL ISSUES BEFORE PUSH

```
