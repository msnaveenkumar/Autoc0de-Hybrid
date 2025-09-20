package steps;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;

public class Example {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            page.navigate("https://members.medibank.com.au/");
            assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Medibank home page"))).isVisible();
            assertThat(page.locator("form[name=\"loginForm\"]")).containsText("Email");
            assertThat(page.locator("form[name=\"loginForm\"]")).containsText("Password");
            assertThat(page.getByLabel("Log in").locator("button[name=\"submitButton\"]")).containsText("Log in");
            assertThat(page.getByLabel("Log in")).containsText("Forgot email or password");
            assertThat(page.getByLabel("Log in").getByRole(AriaRole.LINK)).containsText("Trouble logging in?");
            assertThat(page.locator("#register-control-tab")).containsText("Register");
            assertThat(page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"))).isVisible();
        }
    }
}