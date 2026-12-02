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

import java.util.HashMap;
import java.util.Map;

import static com.cheq.application.constants.statuscode.StatusCodeConstant.*;

@Epic("AP API Testing")
@Feature("Me (Meter Reader)")
public class PostFoundConnectReadingTest extends Hooks {

    String accessToken = JsonReaderUtil.getDataNOde("responses",
            "Authenticate", "tokens", "accessToken");
    String du = JsonReaderUtil.getDataNOde("testdata",
            "du", "MVEZ", "du");
    String bookNo = "1004";

    @Test(priority = 8,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"regression", "user", "ap"},
            description = "Post Found Connect Reading"
    )
    public void testPostFoundConnectReading() {


        //List<Object> payloadList = new ArrayList<>();

        Map<String, Object> mainObject = new HashMap<>();
        Map<String, String> foundConnectPK = new HashMap<>();

        foundConnectPK.put("bookNo", bookNo);
        foundConnectPK.put("meterNo", "M0001");
        foundConnectPK.put("meterRdCode", "83333");
        foundConnectPK.put("type", "FOUND");

        // put bookAccountPK map in main object //
        mainObject.put("foundConnectPK", foundConnectPK);
        mainObject.put("kwhrRdg", "100");
        mainObject.put("currRdgDate", "2026-01-15T08:30:00.000+00:00");
        mainObject.put("latitude", "14.5995");
        mainObject.put("longitude", "120.9842");
        mainObject.put("comments", "");


        // payloadList.add(mainObject);

        Response response = MeMeterReader.postFoundConnectReadings(accessToken, du, bookNo, mainObject);
        System.out.println(response);

        AllureUtil.steps("Validate Post Found Connect Reading");
        CommonAssertions.verifyStatusCode(response, OK);

    }
}