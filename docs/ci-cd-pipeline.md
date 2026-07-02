# CI/CD Pipeline — XConnect UI Automation

| Metadata | |
|---|---|
| **Document Owner** | Innodata QA Team |
| **Repository** | `xconnect-old-ui-automation` |
| **Platform** | GitHub Actions |
| **Last Updated** | 2026-07-03 |
| **Version** | 1.0 |

---

## Table of Contents

1. [Overview](#overview)
2. [Pipeline Architecture](#pipeline-architecture)
3. [Workflow Definitions](#workflow-definitions)
   - [Smoke Tests](#smoke-tests)
   - [Regression Tests](#regression-tests)
4. [Branch Strategy Alignment](#branch-strategy-alignment)
5. [Prerequisites & Setup](#prerequisites--setup)
   - [GitHub Secrets](#github-secrets)
   - [Environment Configuration](#environment-configuration)
6. [Execution Guide](#execution-guide)
   - [Automatic Triggers](#automatic-triggers)
   - [Manual Triggers](#manual-triggers)
   - [Monitoring Runs](#monitoring-runs)
7. [Test Reporting](#test-reporting)
   - [Allure Reports](#allure-reports)
   - [Surefire Reports](#surefire-reports)
   - [GitHub Check Runs](#github-check-runs)
   - [Artifact Retention](#artifact-retention)
8. [Parallel Execution Model](#parallel-execution-model)
9. [Runbook & SLAs](#runbook--slas)
10. [Maintenance Guide](#maintenance-guide)
    - [Adding a New Test Suite](#adding-a-new-test-suite)
    - [Modifying Workflow Triggers](#modifying-workflow-triggers)
    - [Updating Browser Matrix](#updating-browser-matrix)
11. [Security](#security)
    - [Secrets Management](#secrets-management)
    - [Environment Protection](#environment-protection)
12. [Troubleshooting](#troubleshooting)
13. [Appendices](#appendices)
    - [A — Workflow Source Files](#a--workflow-source-files)
    - [B — Related Documentation](#b--related-documentation)

---

## Overview

The CI/CD pipeline automates the execution of UI tests against the XConnect (Global Sourcing) application whenever code changes are pushed, pull requests are opened, or on a scheduled cadence. It provides rapid feedback to developers through smoke tests and comprehensive quality assurance through scheduled regression runs.

### Key Capabilities

| Capability | Description |
|---|---|
| **Continuous Validation** | Smoke tests execute on every push to any branch |
| **Pull Request Gating** | Smoke tests run as a required check on PRs targeting `develop` |
| **Cross-Browser Regression** | Full test suite runs across Chrome, Firefox, and Edge |
| **Scheduled Execution** | Regression runs automatically every night at 02:00 UTC |
| **Manual Trigger** | Any workflow can be triggered on-demand from the GitHub UI |
| **Rich Reporting** | Allure reports, surefire XML artifacts, and inline GitHub check runs |
| **Concurrency Control** | Stale smoke runs cancel automatically; regression runs queue sequentially |
| **Secrets-Driven Configuration** | All sensitive values injected via GitHub Secrets |

---

## Pipeline Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        GitHub Repository                        │
│  xconnect-old-ui-automation                                     │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌──────────────────────────────────────────────────────────────────┐
│                        GitHub Actions                            │
│                                                                   │
│  ┌──────────────────────────────┐  ┌──────────────────────────┐  │
│  │        Smoke Workflow        │  │     Regression Workflow   │  │
│  │                              │  │                          │  │
│  │  Push (any branch) ──────────┤  │  Schedule (02:00 UTC) ───┤  │
│  │  PR → develop ───────────────┤  │  workflow_dispatch ──────┤  │
│  │                              │  │                          │  │
│  │  ┌──────────────────────┐    │  │  ┌────────────────────┐  │  │
│  │  │ Chrome · headless    │    │  │  │ Chrome · headless  │  │  │
│  │  │ @smoke tagged        │    │  │  │ Firefox · headless │  │  │
│  │  │ 30 min timeout       │    │  │  │ Edge · headless    │  │  │
│  │  └──────────────────────┘    │  │  │ 60 min timeout     │  │  │
│  │                              │  │  └────────────────────┘  │  │
│  └──────────────────────────────┘  └──────────────────────────┘  │
│                                                                   │
│  Outputs: Allure Report · Surefire XML · Check Runs              │
└──────────────────────────────────────────────────────────────────┘
```

### Execution Environment

- **Runner**: `ubuntu-latest` (GitHub-hosted)
- **JDK**: Temurin 21
- **Build Tool**: Apache Maven (via `mvn` on PATH)
- **Browsers**: Chrome, Firefox, Edge (pre-installed on runner images)
- **Driver Management**: WebDriverManager (automatic driver resolution)
- **Cache**: Maven repository (`~/.m2/repository`) persisted across runs

---

## Workflow Definitions

### Smoke Tests

| Property | Value |
|---|---|
| **Workflow File** | `.github/workflows/smoke.yml` |
| **Name** | Smoke |
| **Runner Class** | `TestRunSmokeTests` |
| **Tag Filter** | `@smoke` (Cucumber tag) |
| **Feature Files** | All major feature areas (dashboard, user management, project creation, job management, find work, resource pool, contract management, task management, deliver work) |
| **Browser** | Chrome |
| **Headless** | true |
| **Parallelism** | TestNG suite level: `parallel="tests" thread-count="2"` |
| **Timeout** | 30 minutes |
| **Artifacts** | Allure report (14 days), surefire reports (14 days) |

#### Triggers

| Event | Scope | Rationale |
|---|---|---|
| `push` | All branches (`**`) | Immediate feedback on every commit |
| `pull_request` | Target: `develop` | Gating mechanism — PR must pass smoke before merge |

#### Concurrency

```
Group: smoke-{branch|PR head ref}
Cancel in-progress: true
```

This ensures that only the most recent commit on a branch triggers a smoke run. If a developer pushes two commits in quick succession, the first run is cancelled automatically.

#### Steps

1. **Checkout** — `actions/checkout@v4` fetches the repository
2. **Setup JDK 21** — `actions/setup-java@v4` with Temurin distribution; Maven cache enabled
3. **Create download directory** — `mkdir -p /tmp/downloads` (overrides Windows-specific `C:/Downloads/` from `xconnect-config.properties` via `DOWNLOAD_PATH` env var)
4. **Run smoke tests** — `mvn test -DsuiteXmlFile="testng-handroll-grid-smoke-testing.xml" -Dheadless=true -Dbrowser=chrome`
5. **Generate Allure report** — `mvn allure:report` (always runs, even on test failure)
6. **Upload Allure report** — persisted as `allure-smoke` artifact
7. **Upload surefire reports** — persisted as `surefire-smoke` artifact
8. **Publish test results** — `dorny/test-reporter@v1` creates a GitHub check run with pass/fail/skip counts

---

### Regression Tests

| Property | Value |
|---|---|
| **Workflow File** | `.github/workflows/regression.yml` |
| **Name** | Regression |
| **Runner Class** | `TestRunEndToEnd` |
| **Feature Files** | Dashboard, user management, project creation, job management, find work, resource pool, contract management (x2), task management, deliver work (admin and freelancer areas) |
| **Browsers** | Chrome, Firefox, Edge (matrix) |
| **Headless** | true |
| **Parallelism** | TestNG suite level: `parallel="tests" thread-count="2"` |
| **Timeout** | 60 minutes per browser |
| **Artifacts** | Allure reports (30 days), surefire reports (30 days) |

#### Triggers

| Event | Scope | Rationale |
|---|---|---|
| `schedule` | Cron: `0 2 * * *` (daily at 02:00 UTC) | Nightly quality gate |
| `workflow_dispatch` | Manual | On-demand execution for pre-release validation or ad-hoc checks |

#### Concurrency

```
Group: regression
Cancel in-progress: false
```

Regression runs are never cancelled — each scheduled or manual execution completes fully. If a new scheduled trigger fires while a previous regression is still running, it will queue.

#### Browser Matrix

```yaml
strategy:
  fail-fast: false
  matrix:
    browser: [chrome, firefox, edge]
```

All three browsers run in parallel as separate jobs. `fail-fast: false` ensures that a failure in one browser does not cancel the others. Each job produces its own set of artifacts, distinguished by the browser name in the artifact ID.

#### Steps

Identical to the smoke workflow, except:
- Suite XML: `testng-handroll-grid-end-to-end.xml`
- Browser: `${{ matrix.browser }}` (dynamically set per job)
- Artifact names include the browser suffix (e.g., `allure-regression-firefox`)
- Retention: 30 days (longer retention for historical analysis)

---

## Branch Strategy Alignment

The CI/CD pipeline is designed around a **Git Flow** branching model:

```
main ───────────────────────────────────────────────────────
         ▲
         │ (merge after release validation)
         │
develop ──●────────────────────●─────────────────────────────
         ▲                      ▲
         │ PR gate: smoke       │ PR gate: smoke
         │                      │
feature/ ── feature-branch ─────┘
              smoke on push
```

| Branch | Trigger | Workflow | Purpose |
|---|---|---|---|
| `feature/*` | `push` | Smoke | Immediate feedback during development |
| `feature/*` → `develop` | `pull_request` | Smoke | PR gating — must pass before merge |
| `develop` | `push` | Smoke | Post-merge validation |
| `develop` | `schedule` | Regression | Nightly quality assurance |
| `main` | `push` | Smoke | Post-release validation |

### PR Status Checks

The smoke workflow automatically registers as a **required status check** on PRs targeting `develop`. To enforce this:

1. Navigate to **Settings → Branches → Add rule** for `develop`
2. Enable **Require status checks before merging**
3. Select **Smoke / Smoke Tests** from the status check list
4. Optionally enable **Require branches to be up-to-date**

---

## Prerequisites & Setup

### GitHub Secrets

The following secrets must be configured in the repository for the pipelines to function:

| Secret | Source | Purpose | Required For |
|---|---|---|---|
| `PHPSESSID` | `xconnect-config.properties` → `PHPSESSID` | Freelancer session authentication cookie | Smoke + Regression |
| `ADMIN_PHPSESSID` | `xconnect-config.properties` → `ADMIN_PHPSESSID` | Admin session authentication cookie | Smoke + Regression |

#### How to Configure

1. Navigate to **Settings → Secrets and variables → Actions**
2. Click **New repository secret**
3. Add each secret with its corresponding value from the local `xconnect-config.properties`
4. Verify the secrets are marked as **Actions** secrets (not Dependabot or Codespaces)

#### Secret Resolution Order

The `TestConfigManager` class resolves configuration values in the following precedence:

1. **Environment variable** (set via GitHub Actions `env:` or secrets)
2. **Properties file** (`xconnect-config.properties` on disk)

This means pipeline secrets always take precedence over committed configuration, enabling the same codebase to use different credentials per environment without modifying properties files.

---

### Environment Configuration

The pipeline uses the **sandbox** environment by default (`sandbox_url` from `xconnect-config.properties`). To target a different environment:

#### Option 1: Environment-Specific Secrets
Create separate GitHub Environments (e.g., `sandbox`, `production`) with their own `PHPSESSID` values. Reference the environment in the workflow:

```yaml
jobs:
  smoke:
    environment: sandbox  # or "production"
```

#### Option 2: Override Properties via Env Vars
Set any property from `xconnect-config.properties` as a workflow-level or job-level environment variable. The `TestConfigManager` will pick it up automatically:

```yaml
env:
  SANDBOX_URL: https://custom-env.example.com/GlobalSourcing
  PRODUCTION: "false"
```

---

## Execution Guide

### Automatic Triggers

No manual action is required for automatic triggers. The pipeline fires based on events:

| Scenario | What Happens | Where to See It |
|---|---|---|
| Developer pushes to feature branch | Smoke workflow starts automatically | GitHub → Actions → Smoke |
| Developer creates/updates PR → `develop` | Smoke workflow starts as status check | PR page → Checks tab |
| 02:00 UTC daily | Regression workflow starts | GitHub → Actions → Regression |

### Manual Triggers

#### Regression Workflow

1. Navigate to **Actions → Regression**
2. Click **Run workflow** (dropdown button)
3. Select the branch to test from
4. Click **Run workflow**

#### Ad-Hoc Smoke Run

1. Navigate to **Actions → Smoke**
2. Click **Run workflow**
3. Select branch and click **Run workflow**

### Monitoring Runs

1. Navigate to **Actions** in the GitHub repository
2. The left sidebar lists all workflows (Smoke, Regression)
3. Click a workflow to see recent runs
4. Click a specific run to view:
   - **Summary**: Trigger, branch, commit, duration
   - **Jobs**: Individual job statuses (one for smoke; three for regression - one per browser)
   - **Steps**: Detailed step-by-step execution log
   - **Check Runs**: Test pass/fail/skip counts (via dorny/test-reporter)

#### Interpreting Job Status

| Icon | Status | Meaning |
|---|---|---|
| ✅ | Success | All tests passed, all steps completed |
| ❌ | Failure | At least one test failed OR a step errored |
| ⏹️ | Cancelled | Cancelled by concurrency (newer push) or manual cancellation |
| ⏳ | Pending | Queued — waiting for runner availability |

---

## Test Reporting

### Allure Reports

Allure provides rich, interactive test reports with:

- Test execution timeline and duration
- Pass/fail/skip breakdown per feature
- Cucumber/Gherkin scenario details with step-by-step results
- Attachments:
  - **Screenshots** — captured on failure (local execution only)
  - **Browser console logs** — captured on failure (local execution only)
  - **Video recordings** — captured for all scenarios (local execution only)

#### Accessing Reports

1. Open the workflow run in GitHub Actions
2. Scroll to **Artifacts** section at the bottom
3. Download the artifact named:
   - `allure-smoke` (smoke workflow)
   - `allure-regression-{browser}` (regression workflow, one per browser)
4. Extract the archive and open `index.html` in a browser

> **Note**: Allure reports are static HTML files. Due to browser security restrictions, you may need to serve them via a local HTTP server (`npx serve allure-report` or `python -m http.server`).

### Surefire Reports

Raw XML test reports are available for integration with other tooling:

- **Location**: `target/surefire-reports/` within the artifact
- **Format**: JUnit XML (compatible with most CI/CD and reporting tools)
- **Use cases**:
  - Import into test management systems (Jira Zephyr, TestRail, etc.)
  - Feed into custom dashboards
  - Historical data analysis

### GitHub Check Runs

The `dorny/test-reporter` action creates check runs visible directly in the GitHub UI:

- **PR Page**: Check runs appear in the "Checks" section with pass/fail counts
- **Commits**: Check runs appear on the commit status list
- **Summary**: Displays total tests, passed, failed, skipped, and duration at a glance

### Artifact Retention

| Artifact | Smoke | Regression |
|---|---|---|
| Allure Report | 14 days | 30 days |
| Surefire Reports | 14 days | 30 days |

Retention periods are configurable via the `retention-days` parameter in each workflow's `actions/upload-artifact@v4` step. Longer retention for regression supports trend analysis and audit requirements.

---

## Parallel Execution Model

### Test-Level Parallelism

Tests within a single job run in parallel using TestNG's suite-level parallelism:

```xml
<suite name="..." parallel="tests" thread-count="2">
```

- **`parallel="tests"`**: Individual `<test>` blocks run concurrently
- **`thread-count="2"`**: Up to 2 threads execute simultaneously
- **Thread Safety**: `ThreadLocal<WebDriver>` and `ThreadLocal<TestContext>` ensure driver and context isolation per thread

### Job-Level Parallelism (Regression)

The regression workflow runs three jobs in parallel, one per browser:

```
┌─────────────────────┐
│ Regression / chrome │  ← independent job
├─────────────────────┤
│ Regression / firefox│  ← independent job
├─────────────────────┤
│ Regression / edge   │  ← independent job
└─────────────────────┘
```

Each job gets its own runner VM with a fresh environment, browser binary, and WebDriver. There is no shared state between jobs.

### Concurrency Control

| Workflow | Concurrency Key | Cancel In-Progress | Behavior |
|---|---|---|---|
| Smoke | `smoke-{branch}` | `true` | Newer commits cancel older runs on same branch |
| Regression | `regression` | `false` | Jobs queue; never cancel |

---

## Runbook & SLAs

### Expected Runtimes

| Workflow | Browsers | Expected Duration | SLA |
|---|---|---|---|
| Smoke | 1 (Chrome) | ~10-20 minutes | < 30 minutes |
| Regression | 3 (Chrome, Firefox, Edge) | ~15-25 minutes per browser | < 60 minutes per browser |

### Monitoring Cadence

| Time | Action | Owner |
|---|---|---|
| 02:00 UTC (after regression completes) | Review nightly results | QA Team (automated notification) |
| After PR smoke completes | Verify check status before merging | Developer |
| On failed scheduled run | Investigate and triggle within 4 business hours | QA Team |

### Failure Response

| Failure Type | Severity | Response |
|---|---|---|
| Smoke failure on PR | High | Block merge until fixed. Developer investigates same day. |
| Smoke failure on push | Medium | Developer investigates before opening PR. |
| Regression failure (flaky) | Low | Flag test as flaky, suppress, schedule follow-up. |
| Regression failure (real bug) | Critical | File bug ticket, notify engineering lead. |

---

## Maintenance Guide

### Adding a New Test Suite

1. **Create a TestNG suite XML** in `profiles/handrolled-grid/` or at the root level (e.g., `testng-new-feature.xml`)
2. **Create a Cucumber runner class** in `src/test/java/org/innodata/runners/` (e.g., `TestRunNewFeature.java`)
3. **Update the workflow** to reference the new suite:
   ```yaml
   - name: Run new feature tests
     run: mvn test -DsuiteXmlFile="testng-new-feature.xml" -Dheadless=true -Dbrowser=chrome
   ```

### Modifying Workflow Triggers

To change when a workflow runs, edit the `on:` section of the workflow YAML:

```yaml
on:
  push:
    branches:
      - '**'          # All branches
      - '!main'       # Exclude main (optional)
  pull_request:
    branches:
      - develop
      - main          # Add main to PR checks
  schedule:
    - cron: "0 6 * * 1"  # Change to Monday 6 AM only
```

### Updating Browser Matrix

Edit the `matrix.browser` list in the regression workflow:

```yaml
matrix:
  browser: [chrome, firefox]  # Remove edge
```

To add BrowserStack cloud execution:

```yaml
- name: Run BrowserStack tests
  env:
    BROWSERSTACK_USERNAME: ${{ secrets.BROWSERSTACK_USERNAME }}
    BROWSERSTACK_ACCESS_KEY: ${{ secrets.BROWSERSTACK_ACCESS_KEY }}
  run: mvn test -DsuiteXmlFile="testng-handroll-grid-end-to-end.xml" -Dexecution.mode=browserstack -Dbrowser=chrome -Dbs.os=Windows -Dbs.osVersion=11
```

---

## Security

### Secrets Management

| Practice | Implementation |
|---|---|
| **No hardcoded secrets** | All credentials stored as GitHub Secrets |
| **Least privilege** | Only `PHPSESSID` and `ADMIN_PHPSESSID` are exposed |
| **No secret logging** | GitHub Actions automatically masks secret values in logs |
| **No committed secrets** | `xconnect-config.properties` contains placeholder values only |
| **Separation of concerns** | Pipeline secrets are distinct from local development credentials |

### Environment Protection

For production environments, GitHub Environments can enforce approval gates:

1. Create a `production` environment in **Settings → Environments**
2. Add **Required reviewers** (1-2 approvers)
3. Reference the environment in workflow jobs:
   ```yaml
   jobs:
     regression:
       environment: production
   ```
4. Pipeline pauses until approvals are granted

---

## Troubleshooting

### Common Issues

| Symptom | Likely Cause | Resolution |
|---|---|---|
| Tests fail with `401` or login errors | `PHPSESSID` secret is missing, expired, or invalid | Verify the secret exists in GitHub Settings and the session is active |
| `Session ID is null` | WebDriver failed to start | Check browser compatibility; verify runner has the browser installed |
| `Maven build fails` | Dependency resolution issue | Check Maven cache; clear cache via GitHub Actions UI (Manage caches) |
| Tests hang indefinitely | Timeout too low | Increase `timeout-minutes` in the workflow or adjust TestNG timeouts |
| Firefox/Edge tests fail but Chrome passes | Browser-specific compatibility issue | Check browser versions on the runner; update WebDriverManager |
| Allure report not generated | No test results produced | Verify suite XML path and runner class name |
| `dorny/test-reporter` shows no results | Surefire XML not yet written | Ensure step runs after the test step; confirm XML path pattern |

### Checking Runner Logs

1. Navigate to the failed workflow run
2. Click the failed job
3. Expand individual steps to view logs
4. Look for `❌` markers in test output indicating failure points
5. Download surefire artifacts for detailed failure stack traces

### Clearing Maven Cache

If stale dependencies cause build failures:

1. Navigate to **Actions → Manage caches**
2. Locate the Maven cache entry
3. Click **Delete**
4. The next workflow run will re-download all dependencies

---

## Appendices

### A — Workflow Source Files

| File | Location |
|---|---|
| Smoke Workflow | `.github/workflows/smoke.yml` |
| Regression Workflow | `.github/workflows/regression.yml` |
| Smoke TestNG Suite | `testng-handroll-grid-smoke-testing.xml` |
| E2E TestNG Suite | `testng-handroll-grid-end-to-end.xml` |
| Configuration Properties | `xconnect-config.properties` |
| Config Manager | `src/main/java/org/innodata/utils/TestConfigManager.java` |

### B — Related Documentation

| Document | Description |
|---|---|
| `docs/README.md` | Framework documentation index and architecture overview |
| `docs/test-execution-commands.md` | Complete guide to all Maven test commands |
| `docs/test-data-matrix.md` | Feature-to-scenario traceability matrix |
| `docs/page-objects/` | Page Object Model documentation |
| `docs/step-definitions/` | Cucumber step definition documentation |
| `docs/context/` | Test and user context management |
| `docs/utilities/` | Utility class documentation |
| `docs/runners/` | TestNG runner configurations |

---

*Document maintained by the Innodata QA Team. For questions or updates, contact the repository administrators.*
