# SauceDemo – Cypress End-to-End Testing

## Project Overview
Automated end-to-end testing of the SauceDemo website using Cypress.

**Website:** https://www.saucedemo.com/

## Installation & Execution
```bash
npm install
npx cypress open
npx cypress run --browser chrome
```

## Tasks Completed

**Task 1 – Functional UI Testing**
- Valid and invalid login
- Empty field validation
- Menu and page navigation
- Checkout form submission

**Task 2 – Assertions & Reusability**
- Visibility, text and attribute assertions
- Negative assertions
- Element aliases
- Custom login command
- beforeEach hook

**Bonus Tasks**
- Product visibility
- Product sorting
- Logout functionality
- Text verification
- Automatic screenshots

## Test Results

| Test Suite | Passed |
|---|---:|
| Task 1 | 6/6 |
| Task 2 | 6/6 |
| Bonus | 4/4 |
| **Total** | **16/16** |

## Difficulty Faced
Resolved a Cypress "No tests found" issue by correcting the custom commands import and maintaining proper file organization.

## Conclusion
Successfully completed 16 Cypress tests covering login, navigation, checkout, assertions, reusable commands and product functionality.