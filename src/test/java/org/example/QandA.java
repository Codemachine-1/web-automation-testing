package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QandA {

    public static void main (String args[]) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(10000);
        driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user\n");
        driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
        Thread.sleep(3000);
        driver.findElement(By.partialLinkText("login-")).click();

//        String A = "https://uatdmsoneportal.bajajfinserv.in/login";
//        if(A.equals(driver.getCurrentUrl())){
//          System.out.println("String matched");
//        }else
//            System.out.println("String not matched");
//
//        System.out.println(driver.getTitle());

        //driver.quit();

    }
}
