##Selenium IMDb Test 

## Project Description
This project demonstrates automated testing using Selenium WebDriver on the IMDb website.

## Scenario
The test searches for the movie "Interstellar" and verifies that the correct movie page is opened.

## Steps
1. Open IMDb website
2. Verify that the page title contains "IMDb"
3. Type "Interstellar" in the search box
4. Click the search button
5. Select the movie from the results
6. Verify that the movie title is correct
7. Verify that the URL contains the movie ID

## Verification
- Page title contains "IMDb"
- Movie title equals "Interstellar"
- URL contains "tt0816692"

## Technologies Used
- Java
- Selenium WebDriver
- JUnit 5

## How to Run

Run with Chrome:
mvn test -Dbrowser=chrome

Run with Firefox:
mvn test -Dbrowser=firefox

## Project Structure
IMDbSearchTest.java
README.md
