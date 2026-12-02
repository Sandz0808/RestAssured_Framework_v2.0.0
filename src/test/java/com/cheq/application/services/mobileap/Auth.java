package com.cheq.application.services.mobileap;

import com.cheq.application.specifications.RequestSpecs;
import com.cheq.application.utilities.JsonReaderUtil;
import com.cheq.application.utilities.LoggerUtil;
import com.cheq.application.utilities.SaveResponseUtil;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.slf4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.config;
import static io.restassured.RestAssured.given;
import static io.restassured.config.HttpClientConfig.httpClientConfig;

public class Auth {

    private static final Logger log = LoggerUtil.getLogger(Auth.class);

    public static Response loginWithPassword(Map<String, ?> payload) {

        String basicUsername = "login";
        String basicPassword = "YOUR_BASIC_KEY_LOGIN";
        String apiSuite = "v1";

        log.info("========== Login (/v1/login) ==========");
        log.info("Endpoint : {}", "/v1/login");
        log.info("Method   : POST");

        Response response = given()
                .spec(RequestSpecs.requestSpec())
                .auth().preemptive().basic(basicUsername, basicPassword)
                .contentType(ContentType.JSON)
                .header("x-api-suite", apiSuite)
                .config(config().httpClient(httpClientConfig()
                        .setParam("http.connection.timeout", 60000)
                        .setParam("http.socket.timeout", 60000)))
                .body(payload)
                .when()
                .post("https://mobileap-uat.aboitizpower.com" + "/v1/login");

        log.info("Status Code   : {}", response.statusCode());
        log.info("Response Time : {} ms", response.time());

        if (response.statusCode() == 200) {
            SaveResponseUtil.saveResponseBody(response, "Login");
            log.info("Response saved to Login.json");
        }

        return response;
    }
}