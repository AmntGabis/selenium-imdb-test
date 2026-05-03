import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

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
        driver.get("https://www.imdb.com/");

        dismissConsentIfPresent();
        wait.until(ExpectedConditions.titleContains("IMDb"));
        Assertions.assertTrue(driver.getTitle().contains("IMDb"));

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("suggestion-search"))
        );
        searchBox.sendKeys("Interstellar");

        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("suggestion-search-button"))
        );
        searchButton.click();

        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href*='/title/tt0816692/']")
                )
        );
        firstResult.click();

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

    private void dismissConsentIfPresent() {
        List<By> consentLocators = List.of(
                By.cssSelector("button[data-testid='accept-button']"),
                By.cssSelector("button[aria-label*='Accept']"),
                By.cssSelector("button[mode='primary']"),
                By.xpath("//button[contains(., 'Accept')]"),
                By.xpath("//button[contains(., 'I agree')]")
        );

        for (By locator : consentLocators) {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                elements.get(0).click();
                return;
            }
        }
    }
}
