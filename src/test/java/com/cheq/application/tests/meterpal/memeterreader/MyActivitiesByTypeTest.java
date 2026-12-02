package com.cheq.application.tests.meterpal.memeterreader;

import com.cheq.application.assertions.common.CommonAssertions;
import com.cheq.application.hooks.Hooks;
import com.cheq.application.listeners.RetryAnalyzer;
import com.cheq.application.services.meterpal.MeMeterReader;
import com.cheq.application.utilities.AllureUtil;
import com.cheq.application.utilities.JsonReaderUtil;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static com.cheq.application.constants.statuscode.StatusCodeConstant.*;


@Epic("AP API Testing")
@Feature("Me (Meter Reader)")
public class MyActivitiesByTypeTest extends Hooks {

    String accessToken = JsonReaderUtil.getDataNOde("responses",
            "Authenticate", "tokens", "accessToken");
    String paramKey = "activity";
    String paramValue = "DOWNLOAD";


    @Test(priority = 11,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"regression", "user", "ap"},
            description = "My Activities By Type"
    )

    public void testMyBooks() {

        Response response = MeMeterReader.myActivitiesByType(accessToken, "MVEZ", paramKey,  paramValue);

        AllureUtil.steps("Validate My Activities By Type");
        CommonAssertions.verifyStatusCode(response, OK);
        CommonAssertions.verifyResponseBody(response);

    }
}