package stepDefinition;

import Drivers.PlaywrightPageProvider;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.springframework.beans.factory.annotation.Value;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class LoginSteps {

    @Value("${ui.base.url}")
    private String baseUrl;

    @Value("${ui.username}")
    private String username;

    @Value("${ui.password}")
    private String password;

    private final PlaywrightPageProvider pageProvider;
    private final LoginPage loginPage;
    private final HomePage homePage;

    @Given("the user is on the Login page")
    public void theUserIsOnTheLoginPage() {
        pageProvider.getPage().navigate(baseUrl);
    }

    @When("the user enters a valid username")
    public void theUserEnterValidUsername() {
        pageProvider.getPage().getByTestId(loginPage.UsernameInput).fill(username);
    }

    @And("the user enters a valid password")
    public void theUserEnterValidPassword() {
        pageProvider.getPage().getByTestId(loginPage.PasswordInput).fill(password);
    }

    @And("the user clicks the Login button")
    public void theUserClickOnTheLoginButton() {
        pageProvider.getPage().getByTestId(loginPage.LoginButton).click();
    }

    @Then("the user should be redirected to the {string} page")
    public void theUserShouldSeeHeaderValueIs(String headerValue) {
        assertThat(pageProvider.getPage().getByTestId(homePage.Header)).containsText(headerValue);
    }

    @Given("the user is logged in")
    public void theUserIsLoggedIn() {
        pageProvider.getPage().getByTestId(loginPage.UsernameInput).fill(username);
        pageProvider.getPage().getByTestId(loginPage.PasswordInput).fill(password);
        pageProvider.getPage().getByTestId(loginPage.LoginButton).click();
    }
}
