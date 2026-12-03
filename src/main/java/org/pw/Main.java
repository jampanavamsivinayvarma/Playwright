package org.pw;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Playwright Playwright = com.microsoft.playwright.Playwright.create();
        Browser browser = Playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://www.automationexercise.com/");
        page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName(" Signup / Login")).click();
        page.getByPlaceholder("Password").nth(0).fill("123456789");
        page.getByPlaceholder("Email Address").nth(0).fill("jampana.vamsi@vinay.com");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Login")).click();
        Thread.sleep(10000);
        page.locator("[alt=\"ecommerce website products\"]").nth(0).hover();
        Thread.sleep(3000);
        page.locator("(//a[@data-product-id=\"1\"])[1]").click();


    }
}