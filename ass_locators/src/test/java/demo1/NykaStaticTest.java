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

public class NykaStaticTest {

    WebDriver driver;

    @BeforeMethod
    public void browserSetup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void staticTest() throws InterruptedException {

        driver.get("https://www.nykaaman.com");

        Thread.sleep(2000);

        highlight(driver, driver.findElement(By.id("headerMenu")));
        Thread.sleep(2000);

        highlight(driver, driver.findElement(By.className("css-1c42gpo")));
        Thread.sleep(2000);

        highlight(driver, driver.findElement(By.linkText("Skin Care")));
        Thread.sleep(2000);

        highlight(driver, driver.findElement(By.partialLinkText("Health &")));
        Thread.sleep(2000);

        highlight(driver, driver.findElement(By.tagName("path")));
        Thread.sleep(2000);

        WebElement element = driver.findElement(
                By.xpath("//input[@placeholder='Search on Men']")
        );

        element.sendKeys("Watches");
        Thread.sleep(2000);
        element.submit();

        Thread.sleep(2000);

        WebElement a = driver.findElement(By.xpath(
                "//body/div[@id='app']/div[@class='css-e82s8r']/" +
                        "div[@class='css-lgbws3']/div[@class='css-1xsewlh']/" +
                        "div[@id='list-wrapper']/div[@class='product-listing']/" +
                        "div[@id='product-list-wrap']/div[2]/div[1]/div[1]"
        ));

        highlight(driver, a);
        a.click();
    }

    public void highlight(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].setAttribute('style', 'background-color:orange');",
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