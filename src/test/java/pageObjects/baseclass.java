package pageObjects;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class baseclass {
    public static void main (String[] args){
        System.out.println("Launch");
      //  WebDriverManager.chromedriver().setup();
        //WebDriver driver = new ChromeDriver();
        //driver.manage().window().maximize();
        //driver.get("https://in.tradingview.com/chart/");

        WebDriverManager.edgedriver().setup();
        WebDriver driver2 = new EdgeDriver();
        driver2.manage().window().maximize();
        driver2.get("https://in.tradingview.com/chart/");

    }
    }


