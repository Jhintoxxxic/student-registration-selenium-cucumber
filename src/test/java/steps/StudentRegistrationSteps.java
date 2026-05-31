package steps;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class StudentRegistrationSteps {

    WebDriver driver;

    @Given("user opens the student registration form")
    public void user_opens_the_student_registration_form() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    }

    @When("user enters name {string}")
    public void user_enters_name(String name) {
        driver.findElement(By.id("name")).sendKeys(name);
    }

    @When("user enters email {string}")
    public void user_enters_email(String email) {
        driver.findElement(By.id("email")).sendKeys(email);
    }

    @When("user selects gender {string}")
    public void user_selects_gender(String gender) {
        driver.findElement(By.xpath("//label[contains(normalize-space(),'" + gender + "')]")).click();
    }

    @When("user enters mobile number {string}")
    public void user_enters_mobile_number(String mobile) {
        driver.findElement(By.id("mobile")).sendKeys(mobile);
    }

    @When("user enters date of birth {string}")
    public void user_enters_date_of_birth(String dateOfBirth) {
        WebElement dob = driver.findElement(By.id("dob"));
        dob.clear();
        dob.sendKeys(dateOfBirth);
    }

    @When("user enters subject {string}")
    public void user_enters_subject(String subject) {
        driver.findElement(By.id("subjects")).sendKeys(subject);
    }

    @When("user selects hobby {string}")
    public void user_selects_hobby(String hobby) {
        driver.findElement(By.xpath("//label[contains(normalize-space(),'" + hobby + "')]")).click();
    }

    @When("user enters current address {string}")
    public void user_enters_current_address(String address) {
        driver.findElement(By.xpath("//textarea")).sendKeys(address);
    }

    @When("user selects state {string}")
    public void user_selects_state(String state) {
        Select stateDropdown = new Select(driver.findElement(By.id("state")));
        stateDropdown.selectByVisibleText(state);
    }

    @When("user selects city {string}")
    public void user_selects_city(String city) {
        Select cityDropdown = new Select(driver.findElement(By.id("city")));
        cityDropdown.selectByVisibleText(city);
    }

    @When("user submits the registration form")
    public void user_submits_the_registration_form() {
        driver.findElement(By.xpath("//input[@type='submit' or @value='Submit'] | //button[contains(text(),'Submit')]")).click();
    }

    @Then("the form submission should be completed")
    public void the_form_submission_should_be_completed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("selenium_automation_practice"));
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
