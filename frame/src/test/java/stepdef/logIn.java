package stepdef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class logIn {
    WebDriver driver; //Global variable
    WebElement statdropdowncurrency; //Global variable
    WebElement personAge; //Global variable
    @Given("launch")
    public void launch() {
        driver = new ChromeDriver();
        driver.get("https://login.salesforce.com/");
    }

    @When("username {string} & password{string}")
    public void usernamePassword(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.name("pw")).sendKeys(password);
    }

    @Then("click login")
    public void clickLogin() {
        driver.findElement(By.xpath("//*[@id=\"Login\"]")).click();
    }

    @And("Check error message")
    public void checkErrorMessage() {
        String actualError =driver.findElement(By.id("error")).getText();
        System.out.println(actualError);
        String expectedErrors = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
        if (actualError.equals(expectedErrors)){
            System.out.println("working as expected");
        }
        else {
            System.out.println("not working as expected");
        }
    }

    @Given("user able to launch the spicejet web")
    public void userAbleToLaunch() {
        driver = new ChromeDriver();
        driver.manage().window().fullscreen();
        driver.get("https://book.spicejet.com/Login.aspx");
        driver.manage().window().maximize();
    }

    @When("static dropdown validations")
    public void staticDropdownValidations() {
        statdropdowncurrency =driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_DropDownListCurrency"));
        Select selectCurrency = new Select(statdropdowncurrency);
        //selectCurrency.selectByIndex(2);
        //selectCurrency.selectByValue("KWD");
        selectCurrency.selectByVisibleText("AED");
    }
    @And("user can bale to select all the drop down list")
    public void userCanBaleToSelectAllTheDropDownList() {
        int drpDownsize = statdropdowncurrency.findElements(By.tagName("option")).size();
        System.out.println(drpDownsize);
        for ( int i=0;i<drpDownsize;i++){
            String value = statdropdowncurrency.findElements(By.tagName("option")).get(i).getText();
            System.out.println(value);
        }
    }

    @When("Dynamic dropdown validations")
    public void dynamicDropdownValidations() {
        driver.findElement(By.id("divpaxinfo")).click();
        personAge  = driver.findElement(By.name("ControlGroupSearchView$AvailabilitySearchInputSearchView$DropDownListPassengerType_ADT"));
        Select adultAge = new Select(personAge);
        adultAge.selectByIndex(4);
    }

    @And("user can able to select dynamic dropdown")
    public void userCanAbleToSelectDynamicDropdown() {
       int adultAge = personAge.findElements(By.tagName("option")).size();
        System.out.println(adultAge);
        for (int j=0;j<adultAge;j++)
        {
            String values= personAge.findElements(By.tagName("option")).get(j).getText();
            System.out.println(values);
        }
    }

    @When("user can able to launch the browser with css selector normal")
    public void CssSelectorNormal() {
        driver.findElement(By.cssSelector("input[id=ControlGroupSearchView_AvailabilitySearchInputSearchView_RoundTrip]")).click();
       driver.findElement(By.)
    }


}
