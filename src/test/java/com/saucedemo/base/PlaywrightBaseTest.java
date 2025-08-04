package com.saucedemo.base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.nio.file.Paths;
import java.util.Arrays;

public abstract class PlaywrightBaseTest {
    static ThreadLocal<Playwright> pw;
    static ThreadLocal<Browser> browser;
    BrowserContext browserContext;

    public static Page page;

    TestInfo testInfo;

    @BeforeAll
    static void setUpBrowser(){
        pw= ThreadLocal.withInitial(Playwright::create);

        browser=ThreadLocal.withInitial(()->pw.get().chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setArgs(Arrays.asList("--no-sandbox",
                        "--disable-gpu","--disable-extensions"))
                )
        );

        pw.get().selectors().setTestIdAttribute("data-test");
    }


    static void setupTrace(BrowserContext browserContext)
    {
        browserContext.tracing().start(
                new Tracing.StartOptions()
                        .setScreenshots(true)
                        .setSnapshots(true)
                        .setSources(true)
        );
    }

    static void recordTrace(/*TestInfo testInfo,*/BrowserContext context){
        //String traceName=testInfo.getTestMethod().toString();

          context.tracing().stop(
                  new Tracing.StopOptions().setPath(Paths.get("trace.zip"))

        );
    }
    @BeforeEach
    void setup(){
        browserContext= browser.get().newContext();
        page= browserContext.newPage();
        page.navigate("https://www.saucedemo.com/v1/");

        setupTrace(browserContext);
    }

    public static Page getPage(){
        return page;
    }

    @AfterEach
    void teardownContext(){
        recordTrace(browserContext);
        browserContext.close();

    }

    @AfterAll
    static void tearDown(){
        browser.get().close();
        pw.get().close();
    }

}
