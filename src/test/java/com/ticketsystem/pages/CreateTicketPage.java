package com.ticketsystem.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;


@DefaultUrl("/tickets/new")
public class CreateTicketPage extends PageObject {

    @FindBy(id = "ticket-title")
    private WebElementFacade titleInput;

    @FindBy(id = "ticket-description")
    private WebElementFacade descriptionTextarea;

    @FindBy(css = "button[type='submit'].form-button")
    private WebElementFacade submitButton;

    @FindBy(css = ".create-ticket-title")
    private WebElementFacade pageTitleElement;




    public CreateTicketPage() {
        super();
    }


    public CreateTicketPage(WebDriver driver) {
        super(driver);
    }


    public void navigateToCreateTicket() {
        open();
        waitForPageLoad();
    }

    public void enterTitle(String title) {
        titleInput.waitUntilVisible().clear();
        titleInput.sendKeys(title);
    }

    public void enterDescription(String description) {
        descriptionTextarea.waitUntilVisible().clear();
        descriptionTextarea.sendKeys(description);
    }

    public void clickSubmit() {
        submitButton.waitUntilClickable().click();
    }

    public void createTicket(String title, String description) {
        enterTitle(title);
        enterDescription(description);
        clickSubmit();
    }


    public boolean isPageLoaded() {
        try {
            return pageTitleElement.waitUntilVisible().isVisible();
        } catch (Exception e) {
            return false;
        }
    }



    private void waitForPageLoad() {
        titleInput.waitUntilVisible();
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
