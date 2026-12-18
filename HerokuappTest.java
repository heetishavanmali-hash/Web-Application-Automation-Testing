import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HerokuappTest {

    WebDriver driver;
    WebDriverWait wait;

    String url = "https://the-internet.herokuapp.com/";

    // Open browser once before all tests
    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(url);
    }

    // 1
    @Test
    public void textTest() throws InterruptedException {

        driver.get(url);

        String text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("h1"))).getText();

        System.out.println("Website Text: " + text);

        Assert.assertEquals(text, "Welcome to the-internet");

        System.out.println("Text Test Passed");
        
        Thread.sleep(2500);
    }

    // 2
    @Test
    public void buttonTest() throws InterruptedException {

        driver.get(url);

        driver.findElement(By.linkText("Add/Remove Elements")).click();

        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Add Element']")));

        addButton.click();

        WebElement deleteButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("added-manually")));

        Assert.assertTrue(deleteButton.isDisplayed());

        deleteButton.click();

        System.out.println("Button Test Passed");
        Thread.sleep(2500);

    }

    // 3
    @Test
    public void checkboxTest() throws InterruptedException {

        driver.get(url);

        driver.findElement(By.linkText("Checkboxes")).click();

        WebElement checkbox1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//form[@id='checkboxes']/input[1]")));

        WebElement checkbox2 = driver.findElement(
                By.xpath("//form[@id='checkboxes']/input[2]"));

        if (!checkbox1.isSelected()) {
            checkbox1.click();
        }

        if (checkbox2.isSelected()) {
            checkbox2.click();
        }

        Assert.assertTrue(checkbox1.isSelected());

        Assert.assertFalse(checkbox2.isSelected());

        System.out.println("Checkbox Test Passed");
        Thread.sleep(2500);

    }

    // 4
    @Test
    public void clickTest() throws InterruptedException {

        driver.get(url);

        driver.findElement(By.linkText("Form Authentication")).click();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("login"));

        System.out.println("Click Test Passed");
        Thread.sleep(2500);

    }

    // 5
    @Test
    public void keysTest() throws InterruptedException {

        driver.get(url + "key_presses");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("target")));

        input.click();

        input.sendKeys("A");

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.id("result"), "You entered: A"));

        String result = driver.findElement(By.id("result")).getText();

        System.out.println("Key Result: " + result);

        Assert.assertEquals(result, "You entered: A");

        System.out.println("Keys Test Passed");
        Thread.sleep(2500);

    }

    // 6
    @Test
    public void navigationTest() throws InterruptedException {

        driver.get(url);

        driver.findElement(By.linkText("Checkboxes")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkboxes"));

        System.out.println("Current Page: " + driver.getCurrentUrl());

        driver.navigate().back();

        Assert.assertEquals(driver.getCurrentUrl(), url);

        System.out.println("After Back: " + driver.getCurrentUrl());

        driver.navigate().forward();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkboxes"));

        System.out.println("After Forward: " + driver.getCurrentUrl());

        driver.navigate().refresh();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkboxes"));

        System.out.println("Navigation Test Passed");
        Thread.sleep(2500);

    }

    // 7
    @Test
    public void manageTest() throws InterruptedException {

        driver.get(url);

        driver.manage().window().maximize();

        System.out.println(
                "Window Size: " + driver.manage().window().getSize());

        Cookie cookie = new Cookie("testCookie", "hello");

        driver.manage().addCookie(cookie);

        Cookie savedCookie =
                driver.manage().getCookieNamed("testCookie");

        Assert.assertNotNull(savedCookie);

        System.out.println(
                "Cookie Added: " + savedCookie.getValue());

        driver.manage().deleteAllCookies();

        Assert.assertNull(
                driver.manage().getCookieNamed("testCookie"));

        System.out.println("Manage Test Passed");
        Thread.sleep(2500);

    }

    // 8
    @Test
    public void windowsTest() throws InterruptedException {

        driver.get(url);

        driver.findElement(By.linkText("Multiple Windows")).click();

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        wait.until(
                ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                break;
            }
        }

        String heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("h3"))).getText();

        System.out.println("New Window Heading: " + heading);

        Assert.assertEquals(heading, "New Window");

        driver.close();

        driver.switchTo().window(parentWindow);

        Assert.assertTrue(
                driver.getTitle().contains("The Internet"));

        System.out.println("Windows Test Passed");
        Thread.sleep(2500);

    }

    // 
    @AfterClass
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}