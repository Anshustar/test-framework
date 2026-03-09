package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DriverActions {

    public static WebElement getElement(WebDriver driver, String xpath){
        return driver.findElement(By.xpath("xpath"));
        //comment-3
    }

    public static String getText(WebDriver driver, String xpath){
       return getElement(driver, xpath).getText();

    }

}
