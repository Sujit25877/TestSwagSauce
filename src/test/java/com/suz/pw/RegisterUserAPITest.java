package com.suz.pw;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.RequestOptions;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@UsePlaywright
public class RegisterUserAPITest {

    private APIRequestContext request;

    @BeforeEach
    void setup(Playwright playwright){

        request = playwright.request().newContext(
                new APIRequest.NewContextOptions().setBaseURL("https://api.practicesoftwaretesting.com")

        );

    }

    @Test
    void should_register_user(){
        User validUser=User.randomUser();
        var response= request.post("/user/register",
                RequestOptions.create().setHeader("Content-Type","application/json").setData(validUser)
        );

        Assertions.assertThat(response.status()).isEqualTo(201);
        //SoftAssertions.assertSoftly();
    }
    @AfterEach
    void tearDown(){
        request.dispose();
    }

}
