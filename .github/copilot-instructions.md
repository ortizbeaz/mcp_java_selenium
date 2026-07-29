# Repository-wide Copilot Instructions

## Purpose

This repository contains Java UI test automation. Copilot must support both:

- **Greenfield:** create the minimum maintainable framework when none exists.
- **Brownfield:** analyze, preserve reusable components, and refactor incrementally when the existing framework is disorganized.

Default stack when no valid conflicting stack exists:

- Java
- Maven
- Selenium WebDriver
- TestNG
- Page Object Model
- Selenium MCP for browser exploration

## Mandatory workflow

Before exploration or significant code changes:

Ask the intake questions sequentially. Display exactly one unanswered question, wait for the user's response, validate and record it, and only then display the next unanswered question. Never batch two or more intake questions into the same message or `ask_questions` call. If the user already answered a later question, record it and skip it when its turn is reached.

1. Ask the following question in English: **"After exploration, should I create the visual HTML report at `reports/report-exploration-presentation.html`?"** Explain that `create` generates the interactive, business-readable visual report and `skip` does not create or update that HTML file. Offer exactly `create` and `skip`.
2. Ask the following question in English: **"How should I run the browser: visible or headless?"** Explain before requesting a choice:
   - `visible`: the browser window opens and the user can watch the exploration and automated test execution;
   - `headless`: the browser runs in the background and the user will not see the browser window during exploration or automated test execution.
   Offer exactly `visible` and `headless`. Record this as the single browser-mode choice for the entire workflow. The same choice must be used for Selenium MCP exploration, generated or refactored automation configuration, and every validation test run. Do not silently override it later.
3. Ask the following question in English: **"How thoroughly should I test each reached page and business flow?"** Explain each option before requesting a choice:
   - `smoke`: critical happy path and blockers only;
   - `standard`: main flows plus representative validation, negative, boundary, and navigation coverage;
   - `deep`: systematic state transitions, broader negative and boundary coverage, refresh/back/duplicate actions, and relevant edge cases.
   The intensity automatically defines the test types. In the same question, allow the user to include or exclude categories such as positive, negative, boundary, navigation, validation, accessibility, or security-oriented checks. Do not ask a separate test-types question.
4. Ask the following separate question in English: **"How many navigation levels should I explore from the entry page?"** Explain that this controls navigation to other pages, not vertical scrolling. State explicitly that `0` inspects only the entry page but still scrolls that page completely from top to its verified bottom; `1` includes pages reached directly from it; `2` includes one additional level; and `N` is a custom maximum. Every reached finite page is fully scrolled regardless of this answer.
5. Ask the following question in English: **"Which page-exploration limit should I use: basic, medium, high, or custom?"** Explain that this controls the number of pages, pagination, and safety limits for genuinely infinite content; it never limits full top-to-bottom scrolling on a finite page. Present these exact presets:
   - `basic`: 20 unique pages total, 2 pagination pages per listing, 5 infinite-scroll cycles per page, and 100 newly discovered items per listing;
   - `medium` (recommended): 50 unique pages total, 5 pagination pages per listing, 10 infinite-scroll cycles per page, and 200 newly discovered items per listing;
   - `high`: 100 unique pages total, 10 pagination pages per listing, 20 infinite-scroll cycles per page, and 500 newly discovered items per listing;
   - `custom`: user-provided values for all four limits.
6. Ask the following question in English: **"If the site displays a cookie consent banner, should I accept or reject cookies?"** Offer exactly `accept` and `reject`. Apply the choice through the consent UI when the banner appears. If no banner appears, continue and report that no cookie choice was required.
7. Use the HTML-report choice, browser mode, exploration intensity and its type overrides, navigation depth, exploration limits, and cookie-consent choice to define the scope and execution behavior. Do not silently expand beyond or override them.
8. Inspect the repository and detect the current stack, structure, test runner, base classes, Page Objects, waits, configuration, reporting, driver setup, and CI configuration.
9. Classify the repository as greenfield, reusable brownfield, or brownfield requiring refactoring.
10. Reuse valid existing components and conventions.
11. Present a concise plan for structural or destructive changes.
12. Explore the real application with Selenium MCP when browser access is available.
13. Validate relevant locators against the real DOM.
14. Generate or refactor code.
15. Compile and execute the affected tests.
16. Report created files, modified files, execution results, risks, and manual validations.

All user-facing intake questions must be written in English. If the user already supplied the HTML-report choice, browser mode, exploration intensity and type overrides, navigation depth, exploration limits, or cookie-consent choice, confirm and reuse those values instead of asking again. If interactive questions are unavailable, stop and request the missing choices before exploration.

The scrolling contract is not optional and is not reduced by `smoke`, navigation depth `0`, or the `basic` page-exploration preset. For every reached finite page, scroll through all vertical content and verify the bottom. Apply cycle and item limits only after the page is positively classified as infinite or continuously loading. If full scrolling is blocked, record partial coverage and the exact blocker; never report the page as fully explored.

### Stakeholder HTML template contract

When the recorded HTML-report choice is `create`, every `reports/report-exploration-presentation.html` must start from `.github/templates/report-exploration-presentation.template.html`. Never design the report from scratch and never write run-specific data back into the template.

- Preserve the template's exact nine top-level sections, order, IDs, visible headings, base component classes, responsive layout, four estimation rows, seven-column estimation layout, editable rates, and recalculation JavaScript.
- Preserve these six metadata labels verbatim and in order: `Testing Intensity`, `Navigation Depth`, `Exploration Limits`, `Cookie Handling`, `Test Types Included`, and `Repository State`. Replace their values only.
- Replace every `{{...}}` placeholder with evidence from the current exploration. Repeat only the template's page rows, screenshot cards, scenario cards, locator rows, risk items, reusable-component items, recommendation items, and deliverable rows.
- Derive `--brand-primary`, `--brand-primary-contrast`, `--brand-tint`, and `--brand-border` from computed styles observed on stable application header, navigation, CTA, or recurring accent elements. Use a documented accessible neutral fallback only when no defensible application color exists.
- Store retained screenshots under `reports/screenshots/` and reference them with portable paths such as `screenshots/<file>.png`. Every referenced image must exist and have useful alternative text and a business-readable caption.
- Keep scroll details inside `Page Exploration Summary`; do not add a standalone scroll section or any other top-level section.
- Before completion, verify exactly nine ordered sections; all fixed headings and metadata labels; the three template table schemas; exactly four estimation body rows and seven columns; `manualRate` and `aiRate`; input listeners and live recalculation; matching Markdown/HTML scenario IDs and counts; valid image paths; closing `body` and `html`; and no remaining `{{`, `}}`, unrelated sample data, or broken assets.
- A plain evidence dump, shortened skeleton, or independently designed HTML file is non-compliant even when its facts are correct.

Do not assume the repository is empty or that its current architecture is correct.

## Architecture rules

- Do not replace Selenium, TestNG, Maven, Serenity, JUnit, Gradle, reporting, or configuration mechanisms without explicit authorization.
- Do not create a second framework architecture in parallel.
- Do not duplicate `BaseTest`, `BasePage`, driver factories, wait utilities, Page Objects, configuration readers, or reporting utilities.
- Preserve business behavior during refactoring.
- Prefer incremental refactoring over a complete rewrite.
- Do not create unnecessary layers, factories, interfaces, managers, builders, or abstractions.

## Page Object Model

All UI locators and raw WebDriver interactions belong in Page Objects or shared page infrastructure.

Page Objects must:

- Keep locators private.
- Extend or reuse `BasePage`.
- Use centralized explicit waits.
- Expose business-oriented methods.
- Hide Selenium implementation details.
- Return the destination Page Object when useful.
- Verify destination readiness after navigation.

Page Objects must not:

- Contain assertions.
- Contain `@Test` annotations.
- Contain complete scenario orchestration.
- Start or close browsers.
- Read credentials directly.
- Use `Thread.sleep()`.
- Modify application source files.

Tests must:

- Contain scenario orchestration and meaningful assertions.
- Use TestNG when this is the configured runner.
- Call Page Object methods rather than raw WebDriver.
- Never contain `By`, `WebElement`, `driver.findElement()`, browser setup, or hardcoded waits.

## Locator rules

Prefer, in order:

1. Stable `data-testid`
2. Stable `id`
3. Stable `name`
4. Stable `aria-label`
5. Stable semantic attributes
6. Stable CSS
7. Relative XPath only when necessary

Never use absolute XPath, positional selectors, generated classes, long DOM chains, or visual appearance alone when DOM attributes are available.

Validate that each locator identifies the intended element, ideally with exactly one match. Do not invent locators.

## Waits and mandatory navigation readiness

Never use or preserve `Thread.sleep()`.

Reuse the existing wait utility or create a small centralized `Waits` utility with only required methods such as:

- `forElementVisible(By)`
- `forElementClickable(By)`
- `forElementPresent(By)`
- `forUrlContains(String)`
- `forPageLoad()`

Every action that causes navigation, redirection, refresh, route transition, form submission, or replacement of the main page content must verify that the destination is usable before returning.

A navigation method must:

1. Wait for `document.readyState == "complete"` when applicable.
2. Validate at least one destination-specific condition:
    - expected URL or URL segment;
    - stable destination element;
    - visible page heading;
    - primary destination control;
    - authenticated-page control;
    - another stable sentinel.

A Page Object must not return a destination Page Object before confirming destination readiness. Tests must not compensate with sleeps, arbitrary retries, or repeated refreshes.

## Credentials and authentication

Never hardcode usernames, passwords, tokens, or private credentials in source code, prompts, documentation, or committed configuration.

Preferred sources:

1. Environment variables: `E2E_USERNAME`, `E2E_PASSWORD`
2. JVM properties: `test.username`, `test.password`
3. Existing secure repository mechanism
4. Local untracked properties file

Resolve credentials centrally. Fail fast with a safe message when missing. Never print passwords.

The login Page Object receives credentials as parameters and verifies successful authentication using a destination URL and/or stable authenticated-page sentinel.

Variables configured in an IntelliJ Maven Run Configuration are available to that Maven process; do not assume they are automatically available to Selenium MCP.

## Browser execution mode contract

- Use the browser mode recorded during intake throughout exploration, automation generation or refactoring, and validation.
- Map `visible` to `headless: false` and `headless` to `headless: true`.
- Implement the recorded choice once in the centralized driver configuration or factory; never hardcode conflicting browser options in individual tests.
- Every generated test and every validation run must use the recorded choice. Do not replace `headless` with visible mode for validation, and do not replace `visible` with headless mode for convenience, CI, or performance without new explicit user authorization.
- Fail clearly instead of silently falling back to the opposite mode when the selected mode cannot be honored.
- Record the effective browser mode in the automation or refactor result report.

## Application and file protection

- Do not modify, move, rename, or delete application source files without explicit authorization.
- Do not automatically delete files. Report candidates and request approval.
- Do not modify `README.md`; place generated documentation in `README.AGENT.md` or another new file.
- Do not execute destructive actions against unknown or production environments.

## Validation and truthful reporting

After code changes, run the relevant Maven validation, normally:

```bash
mvn clean test
```

Do not claim:

- compilation success without actual Maven success;
- test success without execution;
- authentication success merely because login was clicked;

When blocked, report the blocker and mark mandatory unmet requirements as:

`NON-COMPLIANT — MANUAL REVIEW REQUIRED`

For exploratory work, the Markdown deliverable is always mandatory:

- `reports/exploratory-test-plan.md`

The HTML deliverable is conditional:

- Create `reports/report-exploration-presentation.html` only when the recorded intake choice is `create`.
- When the choice is `skip`, do not create or update the HTML file and do not treat its absence as non-compliance.

Before ending the exploration phase, always verify that the Markdown file exists and is non-empty. When HTML creation was selected, also verify that both files cover the same scope and contain the same scenario IDs and scenario count. The selected HTML report must preserve all required business, visual, evidence, risk, estimation, and volume sections and must also include a business-readable description of every test generated in the Markdown plan. If a required selected deliverable is missing or inconsistent, do not report completion; create or correct it first. If creation is blocked, report `NON-COMPLIANT — MANUAL REVIEW REQUIRED` and identify the missing requirement.
