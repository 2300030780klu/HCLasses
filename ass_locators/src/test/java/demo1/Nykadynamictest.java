package demo1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

public class Nykadynamictest {

    WebDriver driver;

    @BeforeMethod
    public void browserSetup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void dynamicTest() throws InterruptedException {

        driver.get("https://www.nykaaman.com/search/result/?q=watches");

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//h1[contains(@class,'page-title-search')]")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//input[@name='search-suggestions-nykaa']")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//button[@aria-label='Sign in']")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//button[starts-with(@aria-label,'Shopping Bag')]")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//span[contains(@class,'sort-name')]/..")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//div[contains(@class,'productWrapper')]")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//div[contains(@class,'productWrapper')]//h2")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//div[contains(@class,'productWrapper')]//a[contains(@class,'css-qlopj4')]")
        ));

        Thread.sleep(3000);

        highlight(driver, driver.findElement(
                By.xpath("//button[@id='load-more']")
        ));

        Thread.sleep(3000);
    }

    public void highlight(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].setAttribute('style','background-color:orange; border:2px solid red;');",
                element
        );
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}