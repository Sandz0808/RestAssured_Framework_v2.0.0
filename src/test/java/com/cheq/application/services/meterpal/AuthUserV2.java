package com.cheq.application.services.meterpal;

import com.cheq.application.specifications.RequestSpecs;
import com.cheq.application.utilities.LoggerUtil;
import com.cheq.application.utilities.SaveResponseUtil;
import io.restassured.response.Response;
import org.slf4j.Logger;

import java.util.Map;

import static com.cheq.application.constants.ap.ApEndPointConstant.*;
import static io.restassured.RestAssured.config;
import static io.restassured.RestAssured.given;
import static io.restassured.config.HttpClientConfig.httpClientConfig;

public class AuthUserV2 {

    private static final Logger log =
            LoggerUtil.getLogger(AuthUserV2.class);

    public static Response authenticate(Map<String, ?> payload, String du) {

        log.info("========== Authenticating User  ==========");
        log.info("Endpoint: {}", "AUTHENTICATE");
        log.info("Method   :  POST");

        Response response = given()
                .spec(RequestSpecs.requestSpec())
                .config(config().httpClient(httpClientConfig()
                        .setParam("http.connection.timeout", 60000)
                        .setParam("http.socket.timeout", 60000)))
                .body(payload)
                .when()
                .post(APIV2 + du + AUTHENTICATE);

        log.info("Status Code : {}", response.statusCode());
        log.info("Response Time : {} ms",  response.time());

        if (response.statusCode() == 200) {
            SaveResponseUtil.saveResponseBody(response, "Authenticate");
            log.info(" Response saved to Authenticate.json");
        }

        return response;
    }

    public static Response getMyProfile(String token, String du) {
        return given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + GET_MY_PROFILE); // e.g., GET /contacts

    }

    public static Response refreshToken(Map<String, ?> payload, String du) {

        log.info("========== Refresh Token  ==========");
        log.info("Endpoint : {}",  "REFRESH TOKEN");
        log.info("Method   : POST");

        Response response = given()
                .spec(RequestSpecs.requestSpec())
                .config(config().httpClient(httpClientConfig()
                        .setParam("http.connection.timeout", 60000)
                        .setParam("http.socket.timeout", 60000)))
                .body(payload)
                .when()
                .post(APIV2 + du + REFRESH_TOKEN);

        log.info("Status Code  : {}", response.statusCode());
        log.info("Response Time: {} ms", response.time());

        if (response.statusCode() == 200) {
            SaveResponseUtil.saveResponseBody(response, "RefreshToken");
            log.info("Response saved to RefreshToken.json");
        }

        return response;
    }
}