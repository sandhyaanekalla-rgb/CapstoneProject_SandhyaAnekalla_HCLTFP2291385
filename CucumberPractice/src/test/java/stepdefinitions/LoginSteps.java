
package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {

    WebDriver driver;

    @Given("user on the webapage")
    public void user_on_the_webapage() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @When("user given username is {string}")
    public void user_given_username_is(String name) {

        driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys(name);
    }

    @And("user given  password is {string}")
    public void user_given_password_is(String pass) {

        driver.findElement(By.xpath("//*[@id='password']")).sendKeys(pass);
    }

    @And("login button clicked")
    public void login_button_clicked() {

        driver.findElement(By.xpath("//*[@id='login-button']")).click();
    }
}
