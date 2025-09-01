package com.example.factories;

import com.example.pages.LoginPage;
import com.example.pages.TemplatePage;
import com.microsoft.playwright.Page;

public class PageFactory {
    private final Page page;

    public PageFactory(Page page) {
        this.page = page;
    }

    public LoginPage loginPage() {
        return new LoginPage(page);
    }

    public TemplatePage templatePage() {
        return new TemplatePage(page);
    }



}