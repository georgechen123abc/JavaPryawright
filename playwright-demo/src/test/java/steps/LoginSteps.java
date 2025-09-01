package steps;
import hook.Hook;
import io.cucumber.java.en.*;

public class LoginSteps {


    public  LoginSteps(){



    }

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        Hook.factory.loginPage().navigateToLoginPage();
}

    @When("I login as user on home site")
    public void i_login_as_user_on_home_site() {
        Hook.factory.loginPage().navigateToLoginPage();
        Hook.factory.loginPage().inputUserinfo("bddapi@aaxis.io","123abcABC");
    }
    @When("I enter valid {string} and {string}")
    public void i_enter_username_as_and_password_as(String username, String password) {
        Hook.factory.loginPage().inputUserinfo(username,password);
    }

    @Then("I should be on the home page")
    public void i_should_be_on_the_home_page() {
        Hook.factory.loginPage().navigateToHomePage();
    }



}
