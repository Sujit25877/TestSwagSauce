package com.saucedemo.pageObjects;

import com.microsoft.playwright.Page;

public class LoginComponents {
    private  final Page page;

    public LoginComponents(Page page){
        this.page=page;
    }

    public void loginIdAndPwd(String id, String pwd){
      page.locator("//input[@id='user-name']").fill(id);
        page.locator("//input[@id='password']").fill(pwd);
        page.locator("//input[@id='login-button']").click();

    }


}
