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
public class RefreshTokenTest extends Hooks {

    @Test(priority = 2,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"smoke", "auth", "ap"},
            description = "Refresh Token"
    )
    public void testSuccessfulAuthenticate() {

        String refreshToken = JsonReaderUtil.getDataNOde("responses","Authenticate", "tokens", "refreshToken");
        String deviceKey = JsonReaderUtil.getDataNOde("responses","Authenticate", "tokens", "deviceKey");

        Map<String, String> payload = new HashMap<>();
        payload.put("deviceKey", deviceKey);
        payload.put("refreshToken", refreshToken);

        Response response = AuthUserV2.refreshToken(payload, "MVEZ");

        Allure.step("Validate Successful Refresh Token");
        CommonAssertions.verifyStatusCode(response, OK);
        CommonAssertions.verifyResponseBody(response);


    }
}
