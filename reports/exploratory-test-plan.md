# Exploratory Test Plan - Starbucks (www.starbucks.com)

## 1) Coverage Contract (Recorded Intake)
- HTML report: `create`
- Browser mode: `visible` (headless: `false`)
- Testing intensity: `smoke`
- Test type overrides: none specified
- Navigation depth: `0` (entry page only)
- Exploration limits preset: `basic` (20 unique pages, 2 pagination pages/listing, 5 infinite cycles/page, 100 new items/listing)
- Cookie consent handling: `accept`

## 2) Repository Inspection and Classification
- Detected stack: Java 21 + Maven + Selenium 4 + TestNG + WebDriverManager (`pom.xml`).
- Current repository structure is minimal and does not expose `src/` test framework assets yet.
- Classification: **greenfield** (framework assets for Page Objects/tests are not present in this repository state).

## 3) Application Exploration Summary
- Entry page explored: `https://www.starbucks.com/`
- Cookie gate: visible consent UI detected; `Agree` was applied through UI; banner stopped blocking interactions.
- Navigation performed: none (depth contract = `0`).
- Full-page scrolling: completed from top to verified bottom.
  - Final document height: `3161`
  - Bottom verification: `window.innerHeight + window.scrollY >= document.body.scrollHeight` -> `true`
  - Infinite behavior: not detected (content height stabilized quickly).

## 4) Prerequisite and Dependency Map
1. **P-001 Open entry page**
   - Start at `https://www.starbucks.com/`
2. **P-002 Resolve cookie gate**
   - If consent banner is present, click an accept/agree control and verify it no longer blocks the page.
3. **P-003 Baseline page readiness**
   - Confirm page title and primary navigation are available before validations.
4. **P-004 Full scroll precondition for footer checks**
   - Scroll to bottom and verify bottom state before footer assertions.

Dependencies:
- `P-001` -> `P-002` -> `P-003` -> (`TC-001`, `TC-002`)
- `P-003` -> `P-004` -> `TC-003`

## 5) Generated Smoke Scenarios

### TC-001 - Home page loads with primary global navigation
- **Type:** positive / blocker detection
- **Preconditions:** `P-001`, `P-002`, `P-003`
- **Steps:**
  1. Open the Starbucks home page.
  2. Validate top navigation links are rendered (`Menu`, `Rewards`, `Gift Cards`).
  3. Validate account CTAs are available (`Sign in`, `Join now`).
- **Expected result:** critical navigation and account entry points are present and interactable.

### TC-002 - Cookie acceptance removes interaction blocker
- **Type:** validation
- **Preconditions:** `P-001`, `P-002`
- **Steps:**
  1. Detect cookie consent controls.
  2. Click the accept option (`Agree`) when shown.
  3. Verify no visible accept/agree button remains blocking the page.
- **Expected result:** consent overlay no longer blocks test execution on the entry page.

### TC-003 - Entry page can be fully scrolled to its bottom state
- **Type:** navigation coverage (in-page vertical navigation)
- **Preconditions:** `P-001`, `P-002`, `P-003`, `P-004`
- **Steps:**
  1. Start from top of the home page.
  2. Scroll through the full page until height stabilizes.
  3. Verify bottom condition and footer-area content visibility.
- **Expected result:** full finite-page vertical coverage completed with bottom reached.

## 6) Locator Validation Against Real DOM
| Locator strategy | Selector | Result | DOM matches | Visible matches | Notes |
|---|---|---|---:|---:|---|
| CSS | `a.sb-globalNav__desktopLink[href='/menu']` | PASS | 1 | 1 | Stable top navigation entry |
| CSS | `a.sb-globalNav__desktopLink[href='/rewards']` | PASS | 1 | 1 | Stable top navigation entry |
| CSS | `header a[href*='/account/signin']` | PASS (contextual) | 2 | 1 | One desktop visible; hidden responsive duplicate also in DOM |
| CSS | `header a[href*='/account/create']` | PASS (contextual) | 2 | 1 | One desktop visible; hidden responsive duplicate also in DOM |
| XPath | `//button[normalize-space()='Agree' or @aria-label='Agree']` | PASS (state-based) | 0 after action | 0 | Confirms cookie accept control no longer visible after acceptance |

## 7) Visual Evidence
- `reports/screenshots/starbucks-home-top.png`
  - Caption: Home page top section showing primary navigation and account CTAs for smoke baseline.
- `reports/screenshots/starbucks-home-bottom.png`
  - Caption: Home page bottom state confirming full vertical exploration reached verified end of finite content.

## 8) Risks and Considerations
- Cookie consent implementations may vary by geo/session and can reappear on subsequent visits or subdomains.
- Responsive duplicate elements in DOM can affect naive locator uniqueness checks; page-object locators should scope by visible desktop/mobile context.

## 9) Stage 2 Automation Recommendations
- Implement a centralized driver configuration with recorded browser mode `visible` (`headless=false`) as a strict runtime contract.
- Build Page Objects for Home/Header/Footer with explicit waits and destination readiness checks.
- Keep locators attribute-first and context-scoped to avoid hidden responsive duplicates.
