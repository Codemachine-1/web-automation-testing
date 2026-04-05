package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;

public class Standalonetest {

    public static void main (String [] args) throws InterruptedException, IOException {

        WebDriverManager.chromedriver().setup();
        WebDriverManager.firefoxdriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/client");
        driver.manage().window().maximize();
        String newurl = driver.getCurrentUrl();
        System.out.println(driver.getCurrentUrl());
        String Comaparisonurl = "https://rahulshettyacademy.com/client/#/auth/login";
        if (newurl.equals(Comaparisonurl)){
          System.out.println("URL Match Successful");
        } else{
            System.out.println("URL Not Match");
        }
        //driver.quit();


    WebElement Email = driver.findElement(By.id("userEmail"));
        Email.sendKeys("shopping@gmail.com");
      WebElement Password = driver.findElement(By.id("userPassword"));
       Password.sendKeys("Shop@123");
      WebElement LoginButton = driver.findElement(By.id("login"));
       LoginButton.click();
      Thread.sleep(3000);
      WebElement ViewButton = driver.findElement(By.xpath("/html/body/app-root/app-dashboard/section[2]/div[1]/div[2]/div[3]/div/div/button[1]"));
       ViewButton.click();
       Thread.sleep(2000);
       WebElement AddToCartButton = driver.findElement(By.xpath("/html/body/app-root/app-product-details/div/div/div[2]/div/div[1]/button"));
       AddToCartButton.click();     
       Thread.sleep(2000);
       WebElement CartCTA = driver.findElement(By.xpath("/html/body/app-root/app-product-details/app-sidebar/nav/ul/li[4]/button"));
       CartCTA.click();
       Thread.sleep(3000);
       WebElement Checkout = driver.findElement(By.xpath("/html/body/app-root/app-profile/div/div[3]/ul/li[3]/button"));
       Checkout.click();
       WebElement Cardname = driver.findElement(By.xpath("/html/body/app-root/app-order/section/div/div/div[2]/div/div/div[3]/div[1]/form/div/div[1]/div/input"));
      Thread.sleep(2000);
       Cardname.clear();
       Thread.sleep(2000);
       Cardname.sendKeys("123456789");
       WebElement Orderbutton = driver.findElement(By.xpath("//*[contains(@class, 'btnn action__submit')]"));
       Orderbutton.click();
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\Krishna Yadav\\Desktop\\Selenium Screenshots\\test.png");
        FileHandler.copy(src, dest);

    }
}
