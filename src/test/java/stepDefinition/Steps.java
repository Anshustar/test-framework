package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import utils.ConfigReader;
import utils.DriverActions;
import utils.DriverUtils;
import utils.ScreeshotUtils;

import java.time.Duration;


public class Steps {
    DriverUtils driverUtils = new DriverUtils();
    WebDriver driver = driverUtils.getDriver();
    @Given("user has opened the page which is having frames")
    public void user_has_opened_the_page_which_is_having_frames() {

        driverUtils.openBrowser(driver, "https://jqueryui.com/droppable/");
        driverUtils.maximizeBrowser(driver);
        driverUtils.implicitWait(driver, 5);

//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
    }
    @When("user is trying to drag and drop in frame")
    public void user_is_trying_to_drag_and_drop_in_frame() {
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class ='demo-frame']")));
        Actions a = new Actions(driver);
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
        System.out.println(ConfigReader.get("droppable-id"));
        a.dragAndDrop(source,target).build().perform();

//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
    }
    @Then("source has been dragged and dropeed to destination from source")
    public void source_has_been_dragged_and_dropeed_to_destination_from_source() throws Exception{
//    WebElement droppable = driver.findElement(By.xpath("//div[@id='droppable']/p"));
    WebElement droppable = DriverActions.getElement(driver, "//div[@id='droppable']/p");
    String actualText = droppable.getText();
    String expected = "Dropped!";

        ScreeshotUtils.takeScreenshot(driver);
        Assert.assertEquals(actualText,expected);
        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
    }
}
