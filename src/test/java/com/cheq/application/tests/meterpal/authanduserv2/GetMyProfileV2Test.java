package com.cheq.application.tests.meterpal.authanduserv2;

import com.cheq.application.assertions.common.CommonAssertions;
import com.cheq.application.hooks.Hooks;
import com.cheq.application.services.meterpal.AuthUserV2;
import com.cheq.application.utilities.AllureUtil;
import com.cheq.application.utilities.JsonReaderUtil;
import io.qameta.allure.*;
import io.restassured.response.Response;
import com.cheq.application.listeners.RetryAnalyzer;
import org.testng.annotations.Test;
import static com.cheq.application.constants.statuscode.StatusCodeConstant.*;


@Epic("AP API Testing")
@Feature("Auth & User (v2)")
public class GetMyProfileV2Test extends Hooks {

    @Test(priority = 3,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"regression", "user", "ap"},
            description = "Get My Profile v2"
    )
    public void testGetMyProfileV2() {

        String accessToken = JsonReaderUtil.getDataNOde("responses","Authenticate", "tokens", "accessToken");

        Response response = AuthUserV2.getMyProfile(accessToken, "MVEZ");

        AllureUtil.steps("Validate Successful Get My Profile V2");
        CommonAssertions.verifyStatusCode(response, OK);


    }
}