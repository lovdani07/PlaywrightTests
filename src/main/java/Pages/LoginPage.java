package Pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }
    private String unameField = "[data-test=\"username\"]";
    private String pwField = "[data-test=\"password\"]";
    private String loginBtn = "[data-test=\"login-button\"]";

    public void logInWithCreds(String uname, String pw){
        page.fill(unameField, uname);
        page.fill(pwField, pw);
        page.click(loginBtn);
    }
}
