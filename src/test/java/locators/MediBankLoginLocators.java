package locators;

public class MediBankLoginLocators {
    public static final String MEDIBANKHOME_TITLE_XPATH = "//title[text()='Medibank Login – My Medibank']";
    public static final String EMAIL_INPUT_XPATH = "//input[@id='loginEmailInput']";
    public static final String PASSWORD_INPUT_XPATH = "//input[@id='password']";
    public static final String LOGIN_BUTTON_XPATH = "//button/span[text()='Log in']";


    public static final String INGRESAR_LOGIN_BUTTONS_XPATH = "//*[contains(@onclick,'Iniciar')]";
    public static final String INGRESAR_LOGIN_MODAL_BUTTONS_XPATH = "//*[contains(@value,'Iniciar')]";

    public static final String PASS_INPUT_XPATH = "//input[@id='ajax_loginpass']";
    public static final String USER_LOGIN_IMG_XPATH = "//div/img[@class='avatar']";
    public static final String USER_LOGIN_LBL_XPATH = "(//*[contains(text(),'Autoc0de')])[2]";
}