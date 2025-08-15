package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.core.steps.UIInteractions;
import org.openqa.selenium.By;

public class CommonSteps extends UIInteractions {

    @Given("I go to url {string}")
    public void i_go_to_url(String url) {
        openUrl(url);
    }

    @When("I click element with xpath {string}")
    public void i_click_element_with_xpath(String xpath) {
        $(By.xpath(xpath)).click();
    }

    @When("I enter {string} into element with xpath {string}")
    public void i_enter_text_into_element_with_xpath(String text, String xpath) {
        $(By.xpath(xpath)).sendKeys(text);
    }

    @Then("element with xpath {string} should be visible")
    public void element_with_xpath_should_be_visible(String xpath) {
        $(By.xpath(xpath)).shouldBeVisible();
    }

    @Then("element with xpath {string} should contain text {string}")
    public void element_with_xpath_should_contain_text(String xpath, String text) {
        $(By.xpath(xpath)).shouldContainText(text);
    }

    @Then("element with xpath {string} should exist")
    public void element_with_xpath_should_exist(String xpath) {
        boolean exists = getDriver().findElements(By.xpath(xpath)).size() > 0;
        if (!exists) {
            throw new AssertionError("Element with xpath '" + xpath + "' does not exist");
        }
    }

    @When("I wait for element with xpath {string} to be visible")
    public void i_wait_for_element_with_xpath_to_be_visible(String xpath) {
        $(By.xpath(xpath)).waitUntilVisible();
    }

    @Then("element with xpath {string} should have attribute {string} with value {string}")
    public void element_with_xpath_should_have_attribute_with_value(String xpath, String attribute, String value) {
        org.openqa.selenium.WebElement element = getDriver().findElement(By.xpath(xpath));
        String actual = element.getAttribute(attribute);
        if (actual == null || !actual.equals(value)) {
            throw new AssertionError("Expected attribute '" + attribute + "' to have value '" + value + "', but was '" + actual + "'");
        }
    }

    @Then("number of elements with xpath {string} should be {int}")
    public void number_of_elements_with_xpath_should_be(String xpath, int count) {
        int actual = getDriver().findElements(By.xpath(xpath)).size();
        if (actual != count) {
            throw new AssertionError("Expected " + count + " elements, but found " + actual);
        }
    }
}
