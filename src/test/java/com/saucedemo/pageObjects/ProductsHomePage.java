package com.saucedemo.pageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.saucedemo.base.PlaywrightBaseTest;
import org.junit.jupiter.api.Assertions;

public class ProductsHomePage extends PlaywrightBaseTest {
    private  final Page page;

    public ProductsHomePage(Page page) {
        this.page = page;
    }

    public void selectValueOfProductSort(String sortVal, String verifyVal ){
        page.selectOption("select",sortVal);
        Locator productListItem=page.locator("(//div[@class='inventory_item_name'])[1]");
        Assertions.assertEquals(verifyVal, productListItem.innerText());

    }


}
