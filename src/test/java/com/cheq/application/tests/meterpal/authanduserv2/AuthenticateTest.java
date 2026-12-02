package com.cheq.application.tests.meterpal.authanduserv2;

import com.cheq.application.assertions.common.CommonAssertions;
import com.cheq.application.hooks.Hooks;
import com.cheq.application.listeners.RetryAnalyzer;
import com.cheq.application.services.meterpal.AuthUserV2;
import com.cheq.application.utilities.JsonReaderUtil;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static com.cheq.application.constants.statuscode.StatusCodeConstant.OK;


@Epic("AP API Testing")
@Feature("Auth & User (v2)")
public class AuthenticateTest extends Hooks {

    @Test(priority = 1,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"smoke", "auth", "ap"},
            description = "Authenticate"
    )
    public void testSuccessfulAuthenticate() {

        String adminUser = JsonReaderUtil.getDataNOde("testdata","apcredential", "admin", "username");
        String adminPassword = JsonReaderUtil.getDataNOde("testdata","apcredential", "admin", "password");
        String deviceKey = JsonReaderUtil.getDataNOde("responses","Authenticate", "tokens", "deviceKey");
        String deviceGroupKey = JsonReaderUtil.getDataNOde("responses","Authenticate", "tokens", "deviceGroupKey");

        Map<String, String> payload = new HashMap<>();
        payload.put("username", adminUser);
        payload.put("password", adminPassword);
        payload.put("deviceKey", deviceKey);
        payload.put("deviceGroupKey", deviceGroupKey);

        Response response = AuthUserV2.authenticate(payload, "MVEZ");

        Allure.step("Validate Successful Authenticate");
        CommonAssertions.verifyStatusCode(response, OK);
        CommonAssertions.verifyResponseBody(response);
    }
}
