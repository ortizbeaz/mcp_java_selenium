# Copilot SDET Agent Kit — Usage Guide

## Files

```text
.github/
├── copilot-instructions.md
├── agents/
    ├── exploratory-testing.agent.md
    ├── pom-automation.agent.md
    ├── framework-refactor.agent.md
    ├── qa-automation-orchestrator.agent.md
    └── repository-restore.agent.md
└── templates/
    └── report-exploration-presentation.template.html
```

## How Copilot uses them

### Repository-wide instructions

`.github/copilot-instructions.md` is global. Copilot applies it to requests made in the repository when repository instructions are enabled.

You do not need to mention this file in every prompt.

### Custom agents

Files ending in `.agent.md` define selectable custom agents. In IntelliJ:

1. Open GitHub Copilot Chat.
2. Open the agent selector at the bottom.
3. Select the custom agent by name.
4. Send the task prompt.

The custom agent does not automatically read and invoke every other custom agent file. Each selected agent receives the repository-wide instructions plus its own profile. Use the **QA Automation Orchestrator** for the full workflow, or manually switch agents between stages.

Custom agents for JetBrains are currently a preview feature, so labels and UI locations may change.

### Generated Files Cleanup Agent

Use **Generated Files Cleanup Agent** to compare the workspace against an embedded list of the repository's original file names, without using Git or modifying the other agents.

It preserves every original-listed file and treats other files as deletion candidates. Before deletion, it displays every candidate path and asks for explicit confirmation in English. It does not restore missing files or modified content. Because it does not modify the other agents or maintain an activity log, the user must review the preview to confirm that the additional files are generated artifacts intended for deletion.

## Recommended workflow

Before exploration, the selected agent asks these six questions in English and explains each concept before requesting an answer. Questions appear one at a time: the agent waits for the user's answer, records it, and only then displays the next unanswered question. It never groups multiple intake questions into one interaction.

1. **"After exploration, should I create the visual HTML report at `reports/report-exploration-presentation.html`?"** Choose `create` to generate the interactive business report or `skip` to leave that HTML file uncreated and unchanged.
2. **"How should I run the browser: visible or headless?"** Choose `visible` when you want a browser window you can watch during exploration and automated test execution. Choose `headless` when both phases should run in the background with no visible browser window. This single choice is reused by the generated tests and every validation run.
3. **"How thoroughly should I test each reached page and business flow?"** This selects the exploration intensity and its default test types:
   - `smoke`: critical happy path and blockers only.
   - `standard`: main flows plus representative validation, negative, boundary, and navigation coverage.
   - `deep`: systematic state transitions, broader negative and boundary coverage, refresh/back/duplicate actions, and relevant edge cases.
   Test types are not a separate question. The user can customize them in the same answer, for example: `standard, exclude accessibility, and add extra boundary coverage`.
4. **"How many navigation levels should I explore from the entry page?"** This controls navigation to other pages, not vertical scrolling. `0` means the entry page only, but the agent still scrolls it completely from top to its verified bottom. `1` includes directly reached pages, `2` adds the next level, and `N` sets a custom maximum. Every reached finite page is fully scrolled.
5. **"Which page-exploration limit should I use: basic, medium, high, or custom?"** This controls page count, pagination, and safety limits for genuinely infinite content. It never limits complete top-to-bottom scrolling on finite pages:
   - `basic`: 20 unique pages, 2 pagination pages per listing, 5 infinite-scroll cycles per page, and 100 newly discovered items per listing.
   - `medium` (recommended): 50 unique pages, 5 pagination pages per listing, 10 infinite-scroll cycles per page, and 200 newly discovered items per listing.
   - `high`: 100 unique pages, 10 pagination pages per listing, 20 infinite-scroll cycles per page, and 500 newly discovered items per listing.
   - `custom`: user-provided values for all four limits.
6. **"If the site displays a cookie consent banner, should I accept or reject cookies?"** Choose `accept` or `reject`. The agent applies that choice only when the banner appears; otherwise it continues and reports that no cookie choice was required.

Infinite content always stops earlier when two consecutive cycles add no items or when content begins to repeat.

Full finite-page scrolling is mandatory for every intensity, navigation depth, and preset. In particular, `smoke + depth 0 + basic` still means: inspect only the entry page, but scroll that entire page and verify its bottom. If the bottom cannot be reached because of an overlay, error, or other blocker, the agent must report partial coverage instead of completion.

The resulting plan must also include every prerequisite needed to reach the state under test. A checkout test, for example, includes or references the executable login, catalog, product selection, add-to-cart, cart, and checkout navigation flow. Tests must not depend on execution order or state left by another test.

When HTML creation is selected, the agent uses `.github/templates/report-exploration-presentation.template.html` as the required base. It preserves the template's exact nine sections, fixed metadata labels, tables, scenario and screenshot components, responsive styling, editable cost inputs, and recalculation JavaScript. The agent replaces all `{{...}}` placeholders with current exploration evidence, derives the color palette from the explored application, stores screenshots under `reports/screenshots/`, and validates the final report against the template. It does not generate an unrelated HTML design from scratch and never writes run-specific data into the template itself.

### Option A — Controlled staged workflow

1. Select **Exploratory Test Planner**.
2. Ask it to explore and create the test plan.
3. Review the mandatory `reports/exploratory-test-plan.md` and, when `create` was selected, `reports/report-exploration-presentation.html`.
4. Select **POM Automation Engineer**.
5. Ask it to automate selected test IDs.
6. Review execution results.
7. Authorize one locator change and validate healing.

This provides the most control and avoids unnecessary token use.

### Option B — Single agent

Select **QA Automation Orchestrator**. It handles the stages itself and pauses after planning unless the prompt authorizes immediate implementation.

## Important credential note

`E2E_USERNAME` and `E2E_PASSWORD` configured in an IntelliJ Maven Run Configuration are available to that Maven process. They are not guaranteed to be available to the Selenium MCP process.

Do not place credential values in prompts or committed files.

## Example prompt — test plan only

```text
Use Selenium MCP to explore the authorized page.

URL:
<APPLICATION_URL>

HTML report:
Create

Browser mode:
Visible (show the browser window during exploration and automated tests)

Scope:
- Login
- Product catalog
- Product details
- Add to cart
- Cart validation
- Checkout navigation

Navigation depth:
2 route transitions from the entry page

Exploration intensity and test coverage:
Standard; exclude accessibility checks and include additional boundary coverage

Page-exploration limit:
Medium (50 unique pages, 5 pagination pages per listing, 10 infinite-scroll cycles per page, and 200 newly discovered items per listing)

Cookie consent:
Reject

Authentication:
Use the approved local authentication mechanism. Never display or write credential values. Confirm successful login through the destination URL and a stable authenticated-page element.

Deliverables:
Always create:
- reports/exploratory-test-plan.md

Create this file only when the intake choice is `create`:
- reports/report-exploration-presentation.html

Include:
- Smoke, positive, negative, and boundary scenarios
- Priority and automation suitability
- Pages and URLs explored
- Confirmed findings and suspected defects
- A validated locator inventory with match count and stability risk
- Recommended automation order
- Complete prerequisite paths and a scenario dependency map
- A business-readable HTML description for every test in the Markdown plan
- Identical scenario IDs and scenario counts in both reports

After every navigation, verify that the destination page is fully loaded and usable before continuing.

Do not generate or modify Java automation code in this phase.
Do not report completion unless every deliverable selected during intake exists, is non-empty, and is consistent.
```

## Example prompt — automate approved tests

```text
Use reports/exploratory-test-plan.md as the approved source.

Automate these test IDs:
<TC-IDs>

Requirements:
- Java, Selenium WebDriver, TestNG, Maven, and Page Object Model
- Support the existing framework; refactor incrementally if needed
- Private validated locators only in Page Objects
- Assertions only in tests
- No Thread.sleep()
- After every navigation, wait for page load and verify a destination-specific URL or sentinel
- Do not create any raw WebDriver outside the central driver setup
- Read E2E_USERNAME and E2E_PASSWORD through centralized configuration
- Do not modify the application source
- Run mvn clean test
- Create reports/automation-result.md with files changed, locator choices, navigation checks, and execution results

Do not claim success unless Maven and the requested tests actually pass.
```

## Example prompt — plan and automate in one request

```text
Use the QA Automation Orchestrator.

Explore my authorized local e-commerce application at:
<APPLICATION_URL>

Create the visual HTML exploration report.
Run both exploration and generated tests in visible browser mode.

Create a concise exploratory test plan, then immediately automate the five highest-priority stable scenarios.

Requirements:
- Authenticate securely without exposing credentials
- Use Selenium MCP for exploration and locator validation
- Generate Java Selenium TestNG POM tests
- Verify destination readiness after every navigation
- Run mvn clean test
- Produce:
  - reports/exploratory-test-plan.md
  - reports/report-exploration-presentation.html
  - reports/automation-result.md

```
