package com.saucedemo.scenario;

import com.microsoft.playwright.Page;
import com.saucedemo.base.PlaywrightBaseTest;
import com.saucedemo.pageObjects.LoginComponents;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

//@Execution(ExecutionMode.SAME_THREAD)
@DisplayName("Login Scenario")
public class LoginTest extends PlaywrightBaseTest
{

       @Test
       public void loginWithCorrectIdPwd(){

           LoginComponents loginPO= new LoginComponents(PlaywrightBaseTest.getPage());
           loginPO.loginIdAndPwd("standard_user","secret_sauce");
           Assertions.assertEquals(page.locator("//div[@class='product_label']").textContent(),"Products");
       }

    @Test
    public void loginWithIncorrectIdPwd(){

        LoginComponents loginPO= new LoginComponents(PlaywrightBaseTest.getPage());
        loginPO.loginIdAndPwd("standard_userx","secret_sauce");
        Assertions.assertEquals(page.locator("//h3[@data-test='error']").textContent(),"Epic sadface: Username and password do not match any user in this service");

    }




}
