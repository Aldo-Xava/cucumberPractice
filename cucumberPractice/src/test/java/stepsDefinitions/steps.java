package stepsDefinitions;
import io.cucumber.java.en.*;
import io.cucumber.java.PendingException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class steps {
    WebDriver driver;
    @Given("the user is on the nopCommerce login page")
    public void loginPage() {
        driver=new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println(driver.getTitle());
        System.out.println("test");
    }

    @When("the user enters valid credentials \\(username:{string}, password:{string})")
    public void theUserEntersValidCredentialsUsernamePassword(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        System.out.format("enters valid credentials are %s and password: %s%n",arg0,arg1);
    }

    @And("the user clicks on the Login button")
    public void clickOnLogin(){
        //code
    }
    @Then("the user should be redirected to the My Account page")
    public void enter(){
        //code
    }
    @And("the user should see a welcome message \\(message:{string})")
    public void seeMessage(String message){
        System.out.println(message);
        driver.quit();//code
    }

    @Given("put the pointer in the field")
    public void putThePointerInTheField() {
        System.out.println("I put the pointer in the field");
    }

    @When("user enter text \\(mytext:{string})")
    public void userEnterTextMytext(String arg0) {
        System.out.print("The used enter this text: "+arg0);
    }

    @And("user clicks enter")
    public void userClicksEnter() {
        System.out.println("The user click enter");
    }

    @Then("User watch an image")
    public void userWatchAnImage() {
        System.out.println("User watch an image");
    }




    /*
    Given the user is on the nopCommerce login page
    When the user enters valid credentials (username:aldo@test.com, password:"1234")
    And the user clicks on the Login button
    Then the user should be redirected to the My Account page
    And the user should see a welcome message
    */
}
