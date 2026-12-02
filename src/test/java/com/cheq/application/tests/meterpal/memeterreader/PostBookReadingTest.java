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
public class PostBookReadingTest extends Hooks {

    String accessToken = JsonReaderUtil.getDataNOde("responses",
            "Authenticate", "tokens", "accessToken");
    String du = JsonReaderUtil.getDataNOde("testdata",
            "du", "MVEZ", "du");
    String bookNo = "1004";

    @Test(priority = 7,
            retryAnalyzer = RetryAnalyzer.class,
            groups = {"regression", "user", "ap"},
            description = "Post Book Reading"
    )
    public void testPostBookReading() {


        //List<Object> payloadList = new ArrayList<>();

        Map<String, Object> mainObject = new HashMap<>();

        Map<String, String> bookAccountPK = new HashMap<>();
        bookAccountPK.put("bookNo", bookNo);
        bookAccountPK.put("acctNo", "1234567");
        bookAccountPK.put("meterNo", "M0001");

        // put bookAccountPK map in main object
        mainObject.put("bookAccountPK", bookAccountPK);
        mainObject.put("currKwhrRdg", "1000");
        mainObject.put("currRdgDate", "2026-01-15T08:30:00.000+00:00");
        mainObject.put("comments", "");
        mainObject.put("findings", "");
        mainObject.put("misscode", "");
        mainObject.put("meterRdrCode", "01-83333");

       // payloadList.add(mainObject);

        Response response = MeMeterReader.postBooksReading(accessToken, du, bookNo, mainObject);
        System.out.println(response);

        AllureUtil.steps("Validate My found connects");
        CommonAssertions.verifyStatusCode(response, OK);

    }
}