package com.cheq.application.tests.mobileap;

import com.cheq.application.assertions.common.CommonAssertions;
import com.cheq.application.hooks.Hooks;
import com.cheq.application.listeners.RetryAnalyzer;
import com.cheq.application.services.mobileap.Auth;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static com.cheq.application.constants.statuscode.StatusCodeConstant.OK;

@Epic("AP API Testing")
@Feature("Auth & User (v1)")
public class LoginWithPasswordTest extends Hooks {

    @Test(priority = 1,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"smoke", "auth", "mobileap"},
            description = "Login with username, password, and userDevice"
    )
    public void testSuccessfulLogin() {

        Map<String, Object> userDevice = new HashMap<>();
        userDevice.put("type", "SmartPhone");
        userDevice.put("model", "Samsung SM-S918B");
        userDevice.put("deviceIdentifier", "a1b2c3d4-e5f6-7890-abcd-ef1234567890");
        userDevice.put("platform", "Android");
        userDevice.put("appVersion", "2.3.11");
        userDevice.put("appName", "endUser");

        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "cheqtester8");
        payload.put("password", "123456");
        payload.put("userDevice", userDevice);

        Response response = Auth.loginWithPassword(payload);

        Allure.step("Validate Successful Login");
        CommonAssertions.verifyStatusCode(response, OK);
        CommonAssertions.verifyResponseBody(response);
    }
}