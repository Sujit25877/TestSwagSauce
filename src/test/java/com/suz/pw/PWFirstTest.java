package com.suz.pw;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;


public class PWFirstTest {
    static Playwright pw;
    static Browser browser;
    static BrowserContext browserContext;
    static Page page;

    @BeforeAll
    static void setUpBrowser(){
        pw=Playwright.create();
        browser=pw.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setArgs(Arrays.asList("--no-sandbox",
                        "--disable-gpu","--disable-extensions"))
        );

        pw.selectors().setTestIdAttribute("data-test");
    }
    @BeforeEach
    void setup(){
        browserContext= browser.newContext();
         page= browserContext.newPage();
    }

    @DisplayName("Filter by Category")
    //@Test
    void searchForCategory(){

        page.navigate("https://practicesoftwaretesting.com/");

        //page.getByRole(AriaRole.BUTTON).getByText("Categories").click();
        //page.getByTestId("nav-power-tools").click();

    }


    @DisplayName("Fill Contact Form")
    @Test
    void validateTestPage(){
        page.navigate("https://practicesoftwaretesting.com/");
        page.waitForSelector("['test-data=first-name']");
        page.getByRole(AriaRole.MENUBAR, new Page.GetByRoleOptions().setName("Main Menu"))
                .getByText("Contact").click();
        page.getByTestId("first-name").fill("Sujit");
        page.getByTestId("last-name").fill("Kumar");

        page.getByTestId("email").fill("kumarsujt77@gmail.com");
        page.getByTestId("subject").selectOption("Payments");
        page.getByTestId("message").click();
        page.getByTestId("message").fill("Message Message Mesage");
        page.getByTestId("attachment").click();
        Path path = FileSystems.getDefault().getPath("C:\\Users\\simpl\\Documents\\", "TestfileToattach.txt");
        page.getByTestId("attachment").setInputFiles(path);
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("C:\\Users\\simpl\\Documents\\-" +  "testscreen.png")));

        page.waitForCondition(() -> page.getByTestId("subjects").isVisible());

        page.locator("input[type=submit]").click();

        //page.frameLocator()
        //page.frame()
    }

    @DisplayName("Search for Pliers")
    @Test
    void searchForPliers(){
        page.navigate("https://practicesoftwaretesting.com/");

        /*
        page.getByPlaceholder("Search").fill("Pliers");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).click();

        //assertThat(page.locator(".card")).hasCount(4);
        List<String> productsName=page.getByTestId("product-name").allTextContents();
        //Assertions.assertTrue(productsName.stream().allMatch(name -> name.contains("Pliers")));*/
        //page.waitForSelector(".card",new Page.waitForSelectorOptions());

        page.getByRole(AriaRole.BUTTON).getByText("Categories").click();
        page.getByTestId("nav-power-tools").click();
        var filterProducts=page.getByTestId("product-name").allInnerTexts();
        Assertions.assertThat(filterProducts).contains("Sheet Sander","Belt Sander", "Random Orbit Sander");

    }



    @AfterEach
    void teardownContext(){
        browserContext.close();
    }

    @AfterAll
    static void tearDown(){
        browser.close();
        pw.close();
    }
}
