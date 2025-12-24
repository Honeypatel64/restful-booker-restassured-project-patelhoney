package com.restful.booker.testbase;

import com.restful.booker.constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {
    @BeforeClass
    public static void setUp(){
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        RestAssured.port = 8085;
        RestAssured.basePath = Path.BOOKING;
    }
}
