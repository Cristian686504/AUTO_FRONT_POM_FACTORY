package com.ticketsystem.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("/login")
public class LoginPage extends PageObject {

    @FindBy(id = "email")
    private WebElementFacade emailInput;

    @FindBy(id = "password")
    private WebElementFacade passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElementFacade loginButton;

    @FindBy(css = ".auth-error")
    private WebElementFacade errorMessage;

    @FindBy(css = ".auth-title")
    private WebElementFacade pageTitle;


    public LoginPage() {
        super();
    }


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void navigateToLogin() {
        open();
        waitForPageLoad();
    }

    public void enterEmail(String email) {
        emailInput.waitUntilVisible().clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordInput.waitUntilVisible().clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.waitUntilClickable().click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }


    public boolean isPageLoaded() {
        try {
            return pageTitle.waitUntilVisible().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return errorMessage.waitUntilVisible().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return errorMessage.waitUntilVisible().getText();
    }


    private void waitForPageLoad() {
        emailInput.waitUntilVisible();
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
