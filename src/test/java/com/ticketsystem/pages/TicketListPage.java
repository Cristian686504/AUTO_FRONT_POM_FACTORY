package com.ticketsystem.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;


@DefaultUrl("/tickets")
public class TicketListPage extends PageObject {

    private static final String URL_PATH = "/tickets";

    @FindBy(css = ".list-header h1")
    private WebElementFacade pageTitle;

    @FindBy(css = ".tickets-grid")
    private WebElementFacade ticketsGrid;

    @FindBy(css = ".tickets-grid > *")
    private List<WebElementFacade> ticketItems;

    @FindBy(css = ".empty-state")
    private WebElementFacade emptyState;

    @FindBy(css = "a[href='/tickets/new']")
    private WebElementFacade createTicketNavLink;


    
    public TicketListPage() {
        super();
    }

    public TicketListPage(WebDriver driver) {
        super(driver);
    }


    public void navigateToList() {
        open();
        waitForPageLoad();
    }

    public void clickCreateTicket() {
        createTicketNavLink.waitUntilClickable().click();
    }


    public boolean isPageLoaded() {
        try {
            withTimeoutOf(Duration.ofSeconds(15)).waitFor(
                ExpectedConditions.urlContains(URL_PATH));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnTicketListPage() {
        try {
            withTimeoutOf(Duration.ofSeconds(15)).waitFor(
                ExpectedConditions.urlMatches(".*" + URL_PATH + "(?!/new).*"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return pageTitle.waitUntilVisible().getText();
    }

    public int getTicketCount() {
        try {
            ticketsGrid.waitUntilVisible();
            return ticketItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isTicketDisplayed(String ticketTitle) {
        try {
            ticketsGrid.waitUntilVisible();
            List<WebElementFacade> matchingTickets = findAll(
                By.xpath("//*[contains(@class, 'tickets-grid')]//*[contains(text(), '" + ticketTitle + "')]")
            );
            return !matchingTickets.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmptyStateDisplayed() {
        try {
            return emptyState.waitUntilVisible().isVisible();
        } catch (Exception e) {
            return false;
        }
    }


    private void waitForPageLoad() {
        withTimeoutOf(Duration.ofSeconds(15)).waitFor(
            ExpectedConditions.urlContains(URL_PATH));
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
