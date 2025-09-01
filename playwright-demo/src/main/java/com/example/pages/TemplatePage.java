package com.example.pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class TemplatePage extends BasePage{
    private final Locator templateLink;
    private final Locator templateList;
    private final Locator templateName;
    private final Locator templateHeader;

    public TemplatePage(Page page ) {
        super(page);
        templateLink = page.locator("a[data-label=\"Templates\"]");
        templateList = page.locator("div[class=\"rounded border border-neutral-300 bg-white shadow-large mb-4 p-2 l:p-4\"]");
        templateName = page.locator("((//div[@data-testid='spinner'])[2]/div/div[2]/div/div[2]/a)[1]");
        templateHeader = page.locator("//h1[@class='mb-2 font-TitleBold text-primary-500']");
    }
    public void clickTemplateLink() {
        templateLink.click();
    }
    public void selectTemplate() {
        templateList.isVisible();
    }
    public void clickTemplateName() {
        templateName.click();

    }
    public  void templateHeaderIsVisible() {
        templateHeader.isVisible();
    }

}
