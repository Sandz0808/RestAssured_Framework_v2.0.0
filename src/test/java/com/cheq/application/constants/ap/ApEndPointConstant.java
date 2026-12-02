package com.cheq.application.constants.ap;

public class ApEndPointConstant {


    //https://ap-api-readr-gateway-stg.ext.np.sofa.aboitizpower.com/api/v2/VECO/authenticate
    // {{gatewayUrl}}/api/v2/{{du}}


    // API v2
    public static final String APIV2 = "/api/v2/";

    // --Auth & User (v2)---
    public static final String AUTHENTICATE = "/authenticate";
    public static final String GET_MY_PROFILE = "/user/me";
    public static final String REFRESH_TOKEN = "/user/refresh-token";

    // Me (Meter Reader)
    public static final String MY_PROFILE = "/me";
    public static final String MY_BOOKS = "/me/books";
    public static final String MY_BOOK = "/me/books/";
    public static final String MY_ACTIVITIES = "/me/activities";
    public static final String MY_ACTIVITIES_BY_TYPE = "/me/activities/search/findByActivity";








    // -- DU --
    public static final String  VECO = "VECO";


}