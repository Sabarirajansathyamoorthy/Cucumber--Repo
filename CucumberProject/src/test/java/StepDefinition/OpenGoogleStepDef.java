package StepDefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OpenGoogleStepDef {
	WebDriver driver;
	
	@Given("Login Orange HRM site")
	public void login_orange_hrm_site() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	    
	}
	

	@When("user needs to enter username as {string}")
	public void user_needs_to_enter_username_as(String string) {
	    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(string);
	}

	@When("user needs to enter password as {string}")
	public void user_needs_to_enter_password_as(String string) {
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(string);
	}

	@When("click on the login button")
	public void click_on_the_login_button() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("user should be able to login successfully")
	public void user_should_be_able_to_login_successfully() {
	   String title =driver.getTitle();
	   System.out.println(title);
	   
	}




}
