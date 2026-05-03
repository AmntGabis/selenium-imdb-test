# Selenium IMDb Test

## Overview
This project contains a simple UI test written with Selenium WebDriver and JUnit 5.

The test opens IMDb, searches for `Interstellar`, selects the expected result, and verifies:
- the IMDb page is reachable
- the movie title is `Interstellar`
- the final URL contains the IMDb title ID `tt0816692`

## Tech Stack
- Java 17+
- Maven
- Selenium WebDriver
- JUnit 5

## Project Structure
```text
selenium-imdb-test/
├── pom.xml
├── README.md
└── src
    └── test
        └── java
            └── IMDbSearchTest.java
```

## Prerequisites
Make sure the following tools are installed:
- Java
- Maven
- Google Chrome or Mozilla Firefox

Check your local setup:

```bash
java -version
mvn -version
```

## Run the Test
From the project root:

Run with Chrome:
```bash
mvn test -Dbrowser=chrome
```

Run with Firefox:
```bash
mvn test -Dbrowser=firefox
```

If no browser is provided, the test uses Chrome by default.

## Test Scenario
The automated flow is:

1. Open `https://www.imdb.com/`
2. Wait for the page to become usable
3. Handle a consent dialog if it appears
4. Search for `Interstellar`
5. Open the matching movie result
6. Verify the movie title
7. Verify the URL contains `tt0816692`

## Notes
- The test uses Selenium 4 and creates the browser driver from code.
- Depending on your environment, Selenium Manager may automatically resolve the required browser driver.
- UI tests can fail if IMDb changes its page structure, consent flow, or element selectors.
