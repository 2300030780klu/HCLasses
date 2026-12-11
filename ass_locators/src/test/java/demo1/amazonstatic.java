package demo1;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.awt.SystemColor.window;

public class amazonstatic {
    @Test
    public <javascriptExecutor> void main() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        Thread.sleep(3000);
        WebElement c=driver.findElement(By.linkText("Today's Deals"));
        highlight(driver,c);

        WebElement d=driver.findElement(By.partialLinkText("Coupon"));
        highlight(driver,d);

        WebElement e= driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        highlight(driver,e);
        e.sendKeys("laptop under 35000");

        WebElement a=driver.findElement(By.cssSelector("#nav-search-submit-button"));
        highlight(driver,a);
        a.click();

        WebElement b =driver.findElement(By.id("nav-logo"));
        highlight(driver,b);

        JavascriptExecutor js= (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
        WebElement f=driver.findElement(By.className("puisg-col-inner"));
        highlight( driver,f);
        f.click();
//        driver.findElement(By.id("buy-now-button")).click();
    }
    public static void highlight(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border='3px solid red';" + "arguments[0].style.background='yellow';", element);
    }
}