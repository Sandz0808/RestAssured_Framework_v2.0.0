package com.cheq.application.services.meterpal;

import com.cheq.application.specifications.RequestSpecs;
import com.cheq.application.utilities.LoggerUtil;
import io.restassured.response.Response;
import org.slf4j.Logger;
import java.util.Map;
import static com.cheq.application.constants.ap.ApEndPointConstant.*;
import static io.restassured.RestAssured.given;


public class MeMeterReader {

    private static final Logger log =
            LoggerUtil.getLogger(MeMeterReader.class);


    public static Response myProfile(String token, String du) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_PROFILE);

        log.info("  Status Code : {}", response.statusCode());
        log.info(" Response Time  : {} ms", response.time());

        return response;
    }

    public static Response myBooks(String token, String du) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_BOOKS);
        log.info("Status Code  : {}", response.statusCode());
        log.info("Response Time : {} ms", response.time());

        return response;
    }

    public static Response myBook(String token, String du, String bookNo) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_BOOK + bookNo);
        log.info(" Status Code: {}", response.statusCode());
        log.info("Response Time: {} ms", response.time());

        return response;
    }

    public static Response myBookAccount(String token, String du, String bookNo) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_BOOK + bookNo + "/accounts");

        log.info(" Status Code  : {}", response.statusCode());
        log.info("Response Time  : {} ms", response.time());

        return response;
    }

    public static Response myBookAccountDownload(String token, String du, String bookNo) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_BOOK + bookNo + "/accounts/download");

        log.info("  Status Code  : {}", response.statusCode());
        log.info(" Response  Time  : {} ms", response.time());

        return response;
    }

    public static Response myFoundConnects(String token, String du, String bookNo) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_BOOK + bookNo + "/foundConnects");

        log.info("  Status Code: {}", response.statusCode());
        log.info(" Response  Time : {} ms", response.time());

        return response;
    }

    public static Response postBooksReading(String token, String du, String bookNo, Map<String, ?> payload) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .body(payload)
                .when()
                .post(APIV2 + du + MY_BOOK + bookNo + "/accounts");

        log.info(" Status Code : {}", response.statusCode());
        log.info("Response Time   : {} ms", response.time());

        return response;
    }

    public static Response postFoundConnectReadings(String token, String du, String bookNo, Map<String, ?> payload) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .body(payload)
                .when()
                .post(APIV2 + du + MY_BOOK + bookNo + "/foundConnects");

        log.info(" Status Code   : {}", response.statusCode());
        log.info("Response Time    : {} ms", response.time());

        return response;
    }

    public static Response resequenceBookAccount(String token, String du, String bookNo, String paramKey, int paramValue) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .queryParam(paramKey, paramValue)
                .body("{}")
                .when()
                .put(APIV2 + du + MY_BOOK + bookNo + "/accounts/resequence");

        log.info(" Status  Code: {}", response.statusCode());
        log.info("Response  Time: {} ms", response.time());

        return response;
    }

    public static Response myActivities(String token, String du) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .when()
                .get(APIV2 + du + MY_ACTIVITIES);

        log.info("Status Code: {}", response.statusCode());
        log.info(" Response  Time: {} ms", response.time());

        return response;
    }

    public static Response myActivitiesByType(String token, String du, String paramKey, String paramValue) {
        Response response = given()
                .spec(RequestSpecs.requestSpec(token))
                .queryParam(paramKey, paramValue)
                .when()
                .get(APIV2 + du + MY_ACTIVITIES_BY_TYPE);

        log.info("Status Code : {}", response.statusCode());
        log.info(" Response Time: {} ms", response.time());

        return response;
    }

}
