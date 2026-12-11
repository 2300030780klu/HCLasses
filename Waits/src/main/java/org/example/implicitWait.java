package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class implicitWait {
    public static void main(String[] args)
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofDays(10));
        driver.get("https://github.com/login");
        driver.manage().window().maximize();
        driver.findElement(By.id("login_field")).sendKeys("2300030780klu");
        driver.findElement(By.id("password")).sendKeys("pothulamanoj@5115");
        driver.findElement(By.xpath("//input[@data-signin-label='Sign in']")).click();
    }
}
