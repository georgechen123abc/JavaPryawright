package com.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;


public class LoginPage extends BasePage {
    private final Locator loginButton;
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitButton;

    public LoginPage(Page page) {

        super(page);
        loginButton = page.locator("button[data-label='login']");
        emailInput = page.locator("#username");
        passwordInput = page.locator("#password");
        submitButton = page.locator("button[type='submit']");

    }

    public void navigateToLoginPage() {
        page.navigate("https://www.qxo.com");
        page.waitForTimeout(10000);
        loginButton.click();


    }
    public void inputUserinfo(String email, String password) {
        emailInput.fill(email);
        passwordInput.fill(password);
        submitButton.click();
        page.waitForTimeout(6000);
    }

    public void navigateToHomePage() {
        page.navigate("https://www.qxo.com");
    }



    public static void main  (String[] args) {



}}
