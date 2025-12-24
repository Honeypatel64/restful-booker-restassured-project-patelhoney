package com.restful.booker.bookinginfo;

import com.restful.booker.testbase.TestBase;
import com.restful.booker.utils.TestUtils;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.hamcrest.Matchers.hasValue;

@RunWith(SerenityRunner.class)
public class BookingCRUDTestWithSteps extends TestBase {


    static String firstname = "John" + TestUtils.getRandomValue();
    static String lastname = "Smith" + TestUtils.getRandomValue();
    static int totalprice = 199;
    static boolean depositpaid = true;
    static String checkin = "2025-01-01";
    static String checkout = "2025-01-10";
    static int bookingId;
    static  String additionalneeds;


    @Steps
    BookingSteps steps;

    @Title("This will create a new booking")
    @Test
    public void test001(){

        ValidatableResponse response = steps.createBooking(firstname,lastname,totalprice,depositpaid,checkin,checkout,additionalneeds);
        response.statusCode(201);


        }

        @Title("Verify booking exists in the system")
        @Test
        public void test002() {
            HashMap<String,Object> bookingMap = steps.getBookingInfoById(bookingId);
            Assert.assertThat(bookingMap, hasValue(firstname));
        }

        @Title("Update booking details and verify")
        @Test
        public void test003() {

            firstname = firstname + "_Updated";

            steps.updateBooking(bookingId, firstname, lastname, totalprice, depositpaid, checkin, checkout,additionalneeds).statusCode(200);

            HashMap<String,Object> bookingMap = steps.getBookingInfoById(bookingId);
            Assert.assertThat(bookingMap, hasValue(firstname));
        }

        @Title("Delete booking and verify deletion")
        @Test
        public void test004() {

            steps.deleteBooking(bookingId).statusCode(201);

            steps.getAllBookings(bookingId).statusCode(404);
            System.out.println("Booking deleted successfully");
        }
    }


