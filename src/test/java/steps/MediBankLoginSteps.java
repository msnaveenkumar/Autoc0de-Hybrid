package steps;


import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.MediBankLoginPage;


public class MediBankLoginSteps {

    MediBankLoginPage mediBankLoginPage = new MediBankLoginPage();

    @Given("the user is on the Medibank login page")
    public void theUserIsOnTheMedibankLoginPage() {
        mediBankLoginPage.navigateToMainURL();
        mediBankLoginPage.verifyMediBankHomeTitle();
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String userId, String password) {
        mediBankLoginPage.enterUserId(userId);
        mediBankLoginPage.enterPassword(password);

    }
}
