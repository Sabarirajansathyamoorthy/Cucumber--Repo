package StepDefinition;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTableWithHeaderStepDef {
	
	WebDriver driver;
	
	@Given("Login the Orange HRM site")
	public void login_the_orange_hrm_site() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	    
	}

	@When("Enter the below credentials")
	public void enter_the_below_credentials(io.cucumber.datatable.DataTable dataTable) {
		
		//Using this method we can get the data from cucumber data table
		// Here we used 2D array
	    List<List<String>> creds = dataTable.asLists(String.class);
	    String username = creds.get(1).get(0);
	    String password = creds.get(1).get(1);

	    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
	    driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	

	@Then("user can able to login successfully")
	public void user_can_able_to_login_successfully() {
		String title =driver.getTitle();
		   System.out.println(title);
	}



}
