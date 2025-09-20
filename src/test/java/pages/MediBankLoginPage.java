package pages;

import com.core.utility.MasterPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static locators.MediBankLoginLocators.*;


public class MediBankLoginPage extends MasterPage {

    public void navigateToMainURL() {
//        auto_openURLInBrowser();
        auto_openNewURLInBrowser("https://members.medibank.com.au/");
    }

    public void verifyMediBankHomeTitle() {

        Assert.assertEquals(auto_getPageTitle(), "Medibank Login – My Medibank");


    }

    public void enterUserId(String userId) {
        auto_setTextToInput(EMAIL_INPUT_XPATH, userId);
    }
    public void enterPassword(String password) {
        auto_setTextToInput(PASSWORD_INPUT_XPATH, password);
    }
}
