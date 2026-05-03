import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class IMDbSearchTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setup() {
        String browser = System.getProperty("browser", "chrome");

        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
    }

    @Test
    void searchMovieOnIMDb() {
        // Navigation
        driver.get("https://www.imdb.com/");

        // Checking title
        Assertions.assertTrue(driver.getTitle().contains("IMDb"));

        // Typing text in search box
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("suggestion-search"))
        );
        searchBox.sendKeys("Interstellar");

        // Clicking search button
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("suggestion-search-button"))
        );
        searchButton.click();

        // Selecting item from returned results
        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href*='/title/tt0816692/']")
                )
        );
        firstResult.click();

        // Verifying selected item
        WebElement movieTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("span[data-testid='hero__primary-text']")
                )
        );

        Assertions.assertEquals("Interstellar", movieTitle.getText());
        Assertions.assertTrue(driver.getCurrentUrl().contains("tt0816692"));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
