package steps;
import io.cucumber.java.en.*;

import hook.Hook;

public class TemplateSteps {


    public TemplateSteps(){


    }


    @When("I click template button on home page")
    public void i_click_template_button_on_home_page() {
        Hook.factory.templatePage().clickTemplateLink();

    }
    @Then("I should see the template list")
    public void i_should_see_the_template_list() {
        Hook.factory.templatePage().selectTemplate();
    }

    @When("I click the template name on the template list")
    public void i_click_the_template_name_on_the_template_list() {
        Hook.factory.templatePage().clickTemplateName();
    }
    @Then("I should see the template details")
    public void i_should_see_the_template_details() {
        Hook.factory.templatePage().templateHeaderIsVisible();
    }
}
