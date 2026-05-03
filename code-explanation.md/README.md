# Code Explanation

## Purpose
This project automates a simple IMDb search scenario using Selenium WebDriver and JUnit 5.

The goal of the test is to:
- open IMDb
- search for the movie `Interstellar`
- select the expected result
- verify that the correct movie page is opened

## Main Test Flow
The test logic is implemented in `src/test/java/IMDbSearchTest.java`.

The scenario works as follows:

1. Open the IMDb homepage
2. Handle the consent dialog if it appears
3. Verify that the page title contains `IMDb`
4. Type `Interstellar` into the search box
5. Click the search button
6. Click the matching movie result
7. Verify that the opened page belongs to `Interstellar`
8. Verify that the URL contains the movie ID `tt0816692`

## How the Code Is Structured

### `setup()`
This method runs before each test.

It:
- reads the `browser` system property
- starts Firefox if the value is `firefox`
- otherwise starts Chrome
- creates a `WebDriverWait`
- maximizes the browser window

This is what makes the same test work with both Chrome and Firefox.

### `searchMovieOnIMDb()`
This is the actual test method.

It performs the full end-to-end user scenario:
- navigates to IMDb
- checks the page title
- interacts with the search box
- clicks the search button
- chooses the expected result
- verifies title and URL on the final page

### `dismissConsentIfPresent()`
Some environments may show a consent or cookie popup.

This helper method tries a few possible button locators and clicks the dialog away if it is visible.
That makes the test more stable during demos and on different machines.

### `tearDown()`
This method runs after each test and closes the browser with `driver.quit()`.

## Requirement Mapping
This project includes all required Selenium constructs from the assignment:

- Navigation:
  `driver.get("https://www.imdb.com/")`
- Checking title:
  waits for and verifies that the page title contains `IMDb`
- Typing text on a text box:
  enters `Interstellar` into the search field
- Clicking a button that updates the page:
  clicks the search button
- Selecting a result and verifying it:
  opens the movie result and verifies title and URL
- Cross-browser support:
  runs on both Chrome and Firefox using the same code
- No sleep statements:
  uses explicit waits instead of `Thread.sleep`

## Why Explicit Waits Are Used
The code does not use sleep statements.

Instead, it uses `WebDriverWait` and `ExpectedConditions`.
This is better because:
- it waits only as long as needed
- it reduces flaky timing issues
- it follows the assignment requirement

## Verification Strategy
The test verifies success at more than one point:

- homepage title contains `IMDb`
- movie page title text is exactly `Interstellar`
- final URL contains the expected IMDb ID `tt0816692`

This makes the result stronger than checking only one element.

## How to Run
Run with Chrome:

```bash
mvn test -Dbrowser=chrome
```

Run with Firefox:

```bash
mvn test -Dbrowser=firefox
```

## Notes
- UI tests can fail if IMDb changes selectors or layout.
- Consent dialogs may vary by region or browser.
- The test is written to be simple, readable, and suitable for presentation.
