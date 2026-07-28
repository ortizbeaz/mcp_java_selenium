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

Before significant code changes:

Ask the intake questions sequentially. Display exactly one unanswered question, wait for the user's response, validate and record it, and only then display the next unanswered question. Never batch two or more intake questions into the same message or `ask_questions` call. If the user already answered a later question, record it and skip it when its turn is reached.

1. Ask the following question in English: **"How thoroughly should I test each reached page and business flow?"** Explain each option before requesting a choice:
   - `smoke`: critical happy path and blockers only;
   - `standard`: main flows plus representative validation, negative, boundary, and navigation coverage;
   - `deep`: systematic state transitions, broader negative and boundary coverage, refresh/back/duplicate actions, and relevant edge cases.
   The intensity automatically defines the test types. In the same question, allow the user to include or exclude categories such as positive, negative, boundary, navigation, validation, accessibility, or security-oriented checks. Do not ask a separate test-types question.
2. Ask the following separate question in English: **"How many navigation levels should I explore from the entry page?"** Explain that `0` inspects only the entry page, `1` includes pages reached directly from it, `2` includes one additional level, and `N` is a custom maximum.
3. Ask the following question in English: **"Which page-exploration limit should I use: basic, medium, high, or custom?"** Explain that this controls how much content may be inspected and prevents the agent from getting stuck in pagination or infinite scroll. Present these exact presets:
   - `basic`: 20 unique pages total, 2 pagination pages per listing, 5 infinite-scroll cycles per page, and 100 newly discovered items per listing;
   - `medium` (recommended): 50 unique pages total, 5 pagination pages per listing, 10 infinite-scroll cycles per page, and 200 newly discovered items per listing;
   - `high`: 100 unique pages total, 10 pagination pages per listing, 20 infinite-scroll cycles per page, and 500 newly discovered items per listing;
   - `custom`: user-provided values for all four limits.
4. Ask the following question in English: **"If the site displays a cookie consent banner, should I accept or reject cookies?"** Offer exactly `accept` and `reject`. Apply the choice through the visible consent UI when the banner appears. If no banner appears, continue and report that no cookie choice was required.
5. Use exploration intensity and its type overrides, navigation depth, exploration limits, and cookie-consent choice to define the scope and execution behavior. Do not silently expand beyond them.
6. Inspect the repository and detect the current stack, structure, test runner, base classes, Page Objects, waits, configuration, reporting, driver setup, and CI configuration.
7. Classify the repository as greenfield, reusable brownfield, or brownfield requiring refactoring.
8. Reuse valid existing components and conventions.
9. Present a concise plan for structural or destructive changes.
10. Explore the real application with Selenium MCP when browser access is available.
11. Validate relevant locators against the real DOM.
12. Generate or refactor code.
13. Compile and execute the affected tests.
14. Report created files, modified files, execution results, risks, and manual validations.

All user-facing intake questions must be written in English. If the user already supplied exploration intensity and type overrides, navigation depth, exploration limits, or cookie-consent choice, confirm and reuse those values instead of asking again. If interactive questions are unavailable, stop and request the missing choices before exploration.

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

## Default browser execution mode

- Generated or refactored Selenium tests must run with a visible browser by default (`headless: false`).
- Implement this default once in the centralized driver configuration or factory; never hardcode browser options independently in individual tests.
- When the framework exposes a `headless` setting, its missing-value fallback must be `false`. Accept an explicit environment variable, JVM property, or existing configuration value to opt into `headless: true`.
- The first validation execution after generating or refactoring tests must use `headless: false` so browser behavior is observable. Run headless only when the user explicitly requests it or an explicitly supplied execution configuration requires it.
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

For exploratory work, both deliverables are mandatory:

- `reports/exploratory-test-plan.md`
- `reports/report-exploration-presentation.html`

Before ending the exploration phase, verify that both files exist, are non-empty, cover the same scope, and contain the same scenario IDs and scenario count. The HTML report must preserve all required business, visual, evidence, risk, estimation, and volume sections and must also include a business-readable description of every test generated in the Markdown plan. If either file is missing or inconsistent, do not report completion; create or correct it first. If creation is blocked, report `NON-COMPLIANT — MANUAL REVIEW REQUIRED` and identify the missing requirement.
