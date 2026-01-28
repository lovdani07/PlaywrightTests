package StepDefinitions;

import Pages.LoginPage;
import com.microsoft.playwright.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.AssertJUnit.assertEquals;

public class LoginSteps {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;
    LoginPage login;

    @Given("User navigates to Login page")
    public void user_navigates_to_login_page(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        context = browser.newContext();
        page = context.newPage();
        page.navigate("https://www.saucedemo.com/");
    }

    @When("User enters login credentials")
    public void user_enters_login_credentials(){
        login = new LoginPage(page);
        login.logInWithCreds("standard_user", "secret_sauce");
    }

    @Then("User is logged in and moved to main page")
    public void user_is_logged_in_and_moved_to_main_page(){
        assertEquals("https://www.saucedemo.com/inventory.html", page.url());
    }
}
