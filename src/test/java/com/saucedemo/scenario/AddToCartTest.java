package com.saucedemo.scenario;

import com.saucedemo.base.PlaywrightBaseTest;
import com.saucedemo.pageObjects.LoginComponents;
import com.saucedemo.pageObjects.ProductsHomePage;
import org.junit.jupiter.api.Test;

public class AddToCartTest extends PlaywrightBaseTest {

    @Test
    void testSelectePrice(){
        LoginComponents loginPO= new LoginComponents(PlaywrightBaseTest.getPage());
        loginPO.loginIdAndPwd("standard_user","secret_sauce");
        ProductsHomePage pHome=new ProductsHomePage(PlaywrightBaseTest.getPage());
        pHome.selectValueOfProductSort("lohi","Sauce Labs Onesie");


        pHome.selectValueOfProductSort("hilo","Sauce Labs Fleece Jacket");


    }

}
