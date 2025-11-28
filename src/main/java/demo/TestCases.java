package demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");
        String URL = driver.getCurrentUrl();
        if (URL.contains("leetcode")) {
            System.out.println("The URL of the Leetcode homepage contains leetcode");
        } else {
            System.out.println("Does not contains leetcode");
        }
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() {
        System.out.println("Start Test case: testCase02");
        driver.get("https://leetcode.com/");
        driver.findElement(By.linkText("View Questions")).click();
        String URL = driver.getCurrentUrl();
        if (URL.contains("problemset")) {
            System.out.println("Contains problemset");
        } else {
            System.out.println("Does not contains problemset");
        }

        List<WebElement> quesSet = new ArrayList<>();
        quesSet = driver.findElements(
                By.xpath("//*[@id=\"__next\"]/div[1]/div[4]/div/div[2]/div/div[1]/div/div[3]/div[2]/div/a"));
        ArrayList<String> problemName = new ArrayList<>(
                Arrays.asList("Number of Substrings With Only 1s", "Two Sum", "Add Two Numbers",
                        "Longest Substring Without Repeating Characters",
                        "Median of Two Sorted Arrays", "Longest Palindromic Substring"));
        for (int i = 0; i <= 5; i++) {

            System.out.println(quesSet.get(i).getText() + " | " + problemName.get(i) + " | "
                    + quesSet.get(i).getText().contains(problemName.get(i)));

        }
        System.out.println("end Test case: testCase02");
    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03");
        driver.get("https://leetcode.com/");
        driver.findElement(By.linkText("View Questions")).click();
        driver.findElement(By.partialLinkText("Two Sum")).click();
        String URL = driver.getCurrentUrl();
        if (URL.contains("two-sum")) {
            System.out.println("Contains two-sum");
        } else {
            System.out.println("Does not contains two-sum");
        }
        System.out.println("end Test case: testCase03");
    }

    public void testCase04() {
        System.out.println("Start Test case: testCase04");
        driver.get("https://leetcode.com/");
        driver.findElement(By.linkText("View Questions")).click();
        driver.findElement(By.partialLinkText("Two Sum")).click();
        WebElement submission = driver
                .findElement(By.xpath("//*[@id='submissions_tab']/div[2]/div[2]"));
        submission.click();

        WebElement register = driver.findElement(
                By.xpath("//div[@class=\"flex w-full flex-col items-center gap-6\"]/a[contains(text(),\"Register\")]"));
        // Assertion 1
        if (register.isDisplayed()) {
            System.out.println("Register or Sign In is displayed");
        } else {
            System.out.println("Register or Sign In is not displayed");
        }
        // Assertion 2
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(By.xpath(
                                    "//div[@class=\"flex w-full flex-col items-center gap-6\"]/a[contains(text(),\"Register\")]")));
            System.out.println("Register or Sign In is displayed");
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        // Assertion 3
        if (register.getText().contains("Register or Sign In")) {
            System.out.println("Register or Sign In is displayed");
        }
        // Assertion 4
        String message = register.getText();
        System.out.println(message);
        System.out.println("end Test case: testCase04");
    }

}
