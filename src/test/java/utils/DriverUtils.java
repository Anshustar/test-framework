package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DriverUtils {

    public WebDriver getDriver(){
        return new ChromeDriver();
    }

    public void openBrowser(WebDriver driver,String url){
        driver.get(url);
    }

    public void maximizeBrowser(WebDriver driver){
        driver.manage().window().maximize();

    }

    public void implicitWait(WebDriver driver,int seconds){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

}
