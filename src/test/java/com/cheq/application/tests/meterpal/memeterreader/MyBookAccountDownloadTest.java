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
public class MyBookAccountDownloadTest extends Hooks {

    String accessToken = JsonReaderUtil.getDataNOde("responses",
            "Authenticate", "tokens", "accessToken");
    String du = JsonReaderUtil.getDataNOde("testdata",
            "du", "MVEZ", "du");
    String bookNo = "1004";

    @Test(priority = 5,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"regression", "user", "ap"},
            description = "My Book Account Download"
    )

    public void testMyBookDownload() {

        Response response = MeMeterReader.myBookAccountDownload(accessToken, du, bookNo);

        AllureUtil.steps("Validate My Book Account Download");
        CommonAssertions.verifyStatusCode(response, OK);

    }
}