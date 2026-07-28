# Exploratory Test Plan: Starbucks Homepage

**Project:** Starbucks.com Homepage Smoke Testing  
**Scope:** Homepage only (Navigation Depth = 0)  
**Testing Intensity:** Smoke (Critical happy paths and blockers)  
**Exploration Limits:** Basic (20 pages / 2 pagination / 5 scroll cycles / 100 items)  
**Cookie Consent:** Accept  
**Date:** 2026-07-26  
**Application URL:** https://www.starbucks.com  

---

## Scope & Coverage Contract

| Parameter | Value |
|-----------|-------|
| Testing Intensity | Smoke - Critical paths & blockers only |
| Navigation Depth | 0 (Homepage entry page only) |
| Page Exploration Limits | Basic: 20 unique pages, 2 pagination pages, 5 scroll cycles, 100 items |
| Cookie Handling | Accept all cookies via visible UI |
| Test Type Categories | Positive, Navigation |

---

## Page Exploration Summary

### Pages Discovered

| Page ID | Page Name | URL | Status | Notes |
|---------|-----------|-----|--------|-------|
| P-001 | Starbucks Homepage | https://www.starbucks.com | Explored | Entry point; contains hero section, product promotions, global navigation |

### Exploration Results

- **Total Unique Pages Visited:** 1 (homepage only, as per depth=0)
- **Navigation Elements Found:** 6 primary global nav links
- **Blocking Elements:** 1 (cookie consent banner - successfully dismissed with "Accept")
- **Interactive Elements:** 20+ buttons/links identified
- **Product/Content Sections:** 6+ promotional sections visible on homepage

---

## Discovered Business Flows & Test Scenarios

### Primary Flows Initiated from Homepage

All flows originate from the homepage entry point. The following 10 smoke test scenarios cover critical paths:

---

## Test Scenarios

### **Scenario SB-001: Homepage Loads Without Errors After Cookie Consent**

**ID:** SB-001  
**Type:** Positive  
**Complexity:** Basic  

#### Prerequisite
- Browser is at https://www.starbucks.com
- No authentication required

#### Steps
1. Navigate to https://www.starbucks.com
2. Wait for page to be fully loaded (document.readyState == "complete")
3. Locate cookie consent banner with id="truste-consent-content"
4. Click "Agree" button (class="truste-button2")
5. Verify banner is hidden
6. Verify no JavaScript errors in console

#### Expected Result
- Homepage displays correctly
- Banner is dismissed
- No console errors
- Page is usable

#### Evidence
- Screenshot: `01_starbucks_homepage_initial.png` (initial state with banner)
- Screenshot: `02_starbucks_after_cookie_consent.png` (post-consent state)

---

### **Scenario SB-002: Global Navigation - MENU Link Clickable**

**ID:** SB-002  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed

#### Steps
1. Verify MENU link is visible in global navigation
2. Verify MENU link href contains "/menu"
3. Verify element is clickable (offset parent exists)
4. Validate locator: `a[href*="/menu"]`

#### Expected Result
- MENU link is visible and clickable
- Locator identifies exactly 1 element
- Link href points to https://www.starbucks.com/menu

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-003: Global Navigation - REWARDS Link Clickable**

**ID:** SB-003  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed

#### Steps
1. Verify REWARDS link is visible in global navigation
2. Verify REWARDS link href contains "/rewards"
3. Verify element is clickable
4. Validate locator: `a[href*="/rewards"]`

#### Expected Result
- REWARDS link is visible and clickable
- Locator identifies exactly 1 element
- Link href points to https://www.starbucks.com/rewards

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-004: Global Navigation - GIFT CARDS Link Clickable**

**ID:** SB-004  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed

#### Steps
1. Verify GIFT CARDS link is visible in global navigation
2. Verify GIFT CARDS link href contains "/gift"
3. Verify element is clickable
4. Validate locator: `a[href*="/gift"]`

#### Expected Result
- GIFT CARDS link is visible and clickable
- Locator identifies exactly 1 element
- Link href points to https://www.starbucks.com/gift

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-005: Store Locator - Find a Store Link Clickable**

**ID:** SB-005  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed

#### Steps
1. Verify "Find a store" link is visible in global navigation
2. Verify link href contains "/store-locator"
3. Verify element is clickable
4. Validate locator: `a[href*="/store-locator"]`

#### Expected Result
- "Find a store" link is visible and clickable
- Locator identifies the correct element
- Link href points to https://www.starbucks.com/store-locator

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-006: Authentication Flow - Sign In CTA Accessible**

**ID:** SB-006  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed
- User is not authenticated

#### Steps
1. Verify "Sign in" link is visible in global navigation
2. Verify "Sign in" link href contains "/account/signin"
3. Verify element is clickable
4. Validate locator: `a[href*="/account/signin"]`

#### Expected Result
- "Sign in" link is visible and clickable
- Locator identifies exactly 1 element
- Link href points to https://www.starbucks.com/account/signin?ReturnUrl=%2F

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-007: Account Creation - Join Now CTA Accessible**

**ID:** SB-007  
**Type:** Positive, Navigation  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed
- User is not authenticated

#### Steps
1. Verify "Join now" button/link is visible in global navigation
2. Verify "Join now" link href contains "/account/create"
3. Verify element is clickable
4. Validate locator: `a[href*="/account/create"]`

#### Expected Result
- "Join now" link is visible and clickable
- Locator identifies exactly 1 element
- Link href points to https://www.starbucks.com/account/create

#### Evidence
- Validated in DOM analysis

---

### **Scenario SB-008: Cookie Consent Banner Dismissal**

**ID:** SB-008  
**Type:** Positive  
**Complexity:** Basic  

#### Prerequisite
- Browser is at https://www.starbucks.com with clean cookies

#### Steps
1. Navigate to https://www.starbucks.com
2. Wait for page load
3. Locate cookie banner by id: "#truste-consent-content"
4. Locate "Agree" button: ".truste-button2"
5. Click "Agree" button
6. Wait for banner to be hidden
7. Verify no banner element is visible

#### Expected Result
- Banner appears on first load
- "Agree" button is clickable
- Banner disappears after click
- Page remains usable

#### Evidence
- Screenshot: `01_starbucks_homepage_initial.png` - Banner visible
- Screenshot: `02_starbucks_after_cookie_consent.png` - Banner dismissed

---

### **Scenario SB-009: Homepage Product Promotions Display**

**ID:** SB-009  
**Type:** Positive  
**Complexity:** Basic  

#### Prerequisite
- Homepage is loaded
- Cookie consent completed

#### Steps
1. Verify hero section displays "It's a great day for coffee Start an order"
2. Verify product promotions are visible:
   - "New Blended Energy Refreshers"
   - "Last chance for s'mores"
   - "It's Starbucks summer"
   - "New Passionfruit Guava Refreshers"
   - "Go-to favorites + protein boost"
3. Verify promotional content contains clickable elements
4. Scroll page to ensure dynamic content loads

#### Expected Result
- All promotional headlines are visible
- Content displays in expected order
- No missing images or broken layouts
- Scroll reveals additional content sections

#### Evidence
- Screenshot: `02_starbucks_after_cookie_consent.png` - Above-fold content
- Screenshot: `03_starbucks_content_scroll1.png` - Scrolled content

---

### **Scenario SB-010: Page Load - No JavaScript Errors**

**ID:** SB-010  
**Type:** Positive  
**Complexity:** Basic  

#### Prerequisite
- Browser DevTools can capture console output
- No extensions interfering with scripts

#### Steps
1. Navigate to https://www.starbucks.com
2. Wait for document.readyState == "complete"
3. Query browser console for errors via `mcp_selenium_diagnostics`
4. Verify no critical JavaScript errors logged

#### Expected Result
- Console has no errors
- Page functions normally
- All interactive elements respond to clicks

#### Evidence
- Diagnostic capture via Selenium MCP

---

## Locator Validation Summary

All locators were validated against the real DOM and identified exactly as intended:

| Locator | Status | Element | Visible |
|---------|--------|---------|---------|
| `a[href*="/menu"]` | ✓ Validated | A - MENU | Yes |
| `a[href*="/rewards"]` | ✓ Validated | A - REWARDS | Yes |
| `a[href*="/gift"]` | ✓ Validated | A - GIFT CARDS | Yes |
| `a[href*="/store-locator"]` | ✓ Validated | A - Find a store | Yes |
| `a[href*="/account/signin"]` | ✓ Validated | A - Sign in | Yes |
| `a[href*="/account/create"]` | ✓ Validated | A - Join now | Yes |
| `nav.sb-globalNav__nav` | ✓ Validated | NAV - Global Navigation | Yes |
| `#truste-consent-content` | ✓ Validated | DIV - Cookie Banner | Dismissable |
| `.truste-button2` | ✓ Validated | BUTTON - Agree | Clickable |

---

## Test Dependency & Prerequisite Map

```
┌─────────────────────────────────────────────────────────────┐
│ Homepage Entry (https://www.starbucks.com)                  │
└──────────────┬──────────────────────────────────────────────┘
               │
       ┌───────┴──────────┬─────────────────────────┐
       │                  │                         │
   [SB-001]          [SB-008]               [SB-009]
   Load & Cookies    Cookie Consent        Promotions
       │              │                         │
       └──────┬────────┴──────┬──────────────────┘
              │               │
         ┌────────┬───────┬────────┬───────┬────────┐
         │        │       │        │       │        │
      [SB-002] [SB-003] [SB-004] [SB-005] [SB-006] [SB-007]
      MENU     REWARDS  GIFT     STORE    SIGNIN   JOIN
       │        │       │        │       │        │
       └────────┴───────┴────────┴───────┴────────┘
                      │
                  [SB-010]
              JS Errors Check

All tests are independent after SB-001 (page load) completes.
SB-008 must run with fresh cookies; others can run in any order.
SB-010 is a system check, not dependent on other tests.
```

---

## Risks & Considerations

### Identified Risks

1. **Cookie Banner Timing**: Banner may load asynchronously; waits must use explicit conditions
2. **Dynamic Content**: Promotional sections may load via JavaScript; scroll tests need waits
3. **Responsive Design**: Desktop navigation may differ from mobile; tests target desktop
4. **Localization**: Links may change based on user locale; validation used relative href selectors
5. **Session State**: Sign in/Join buttons may behave differently if already authenticated

### Mitigations

- Use explicit waits for banner visibility
- Wait for images/content before assertions
- Target desktop viewport by default
- Use href attribute matchers instead of hard text
- Run tests with fresh browser state

---

## Framework & Existing Components Assessment

### Repository State: BROWNFIELD

**Current Structure:**
- Maven build configured (Java 21, TestNG 7.10.2, Selenium 4.19.1)
- WebDriverManager for driver management
- Test directory structure compiled but source missing
- No existing Page Objects or BaseTest classes in source

**Reusable Components:**
- Maven POM dependencies are current and stable
- TestNG surefire plugin properly configured
- WebDriverManager handles driver setup

**Recommendations:**
- Create base test class for common setup
- Implement Page Object Model for reusability
- Centralize explicit waits (Waits utility)
- Create StarbucksHomePage POM for homepage locators

---

## Estimation Summary

**Testing Intensity:** Smoke (Critical paths)  
**Scenarios Generated:** 10 test cases  
**Estimated Effort:**

| Category | Manual Time | AI-Assisted Time |
|----------|-------------|------------------|
| Exploration & Report | 4 hours | 10 minutes |
| Framework Setup (basic POM) | 2 hours | 10 minutes |
| Per-Test Implementation (10 basic tests × 3h each) | 30 hours | 100 minutes |
| Validation & Stabilization | 1 hour | 10 minutes |
| **TOTAL** | **37 hours** | **2 hours 10 minutes** |

**Cost Estimate** (manual $50/h, AI-assisted $10/h):
- Manual: 37h × $50 = **$1,850**
- AI-Assisted: 2.17h × $10 = **$22**
- **Total Cost: $1,872**
- **Estimated Savings: $1,828** (if completed with AI assistance)

---

## Next Steps

1. Review and approve this exploratory test plan
2. If approved, proceed to **Stage 2 — Automate**:
   - Create StarbucksHomePage Page Object
   - Create StarbucksSmokeTest TestNG test class
   - Implement 10 scenarios
   - Execute with headless=false
   - Generate automation results report
3. Validate all tests pass
4. Report automation results

---

## Sign-Off

**Exploration Status:** ✓ COMPLETE  
**Deliverable:** `reports/exploratory-test-plan.md`  
**Related Files:**
- `reports/01_starbucks_homepage_initial.png`
- `reports/02_starbucks_after_cookie_consent.png`
- `reports/03_starbucks_content_scroll1.png`
- `reports/report-exploration-presentation.html`

**Approved for Automation:** Pending User Review

