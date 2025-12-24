package com.restful.booker.bookinginfo;

import com.restful.booker.constants.EndPoints;
import com.restful.booker.model.BookingPojo;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

import java.util.HashMap;

public class BookingSteps {

        @Step("Creating booking with firstname: {0}, lastname: {1}, totalprice: {2}, depositpaid: {3}")
        public ValidatableResponse createBooking(String firstname,
                                                 String lastname,
                                                 int totalprice,
                                                 boolean depositpaid,
                                                 String checkin,
                                                 String checkout,
                                                 String additionalneeds) {

//            BookingPojo.BookingDates dates = new BookingPojo.BookingDates();
//            dates.setCheckin(checkin);
//            dates.setCheckout(checkout);

            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstName(firstname);
            bookingPojo.setLastName(lastname);
            bookingPojo.setTotalPrice(totalprice);
            bookingPojo.setDepositPaid(depositpaid);
//            bookingPojo.setBookingDates(dates);
            bookingPojo.setAdditionalNeeds(additionalneeds);

            return SerenityRest.given()
                    .header("Content-Type", "application/json")
                    .body(bookingPojo)
                    .post(EndPoints.CREATE_BOOKINGS)
                    .then();
        }

        @Step("Getting booking info by bookingId: {0}")
        public HashMap<String, Object> getBookingInfoById(int bookingId) {
            return SerenityRest.given()
                    .pathParam("bookingId", bookingId)
                    .when()
                    .get(EndPoints.GET_BOOKING_WITH_ID)
                    .then()
                    .statusCode(200)
                    .extract()
                    .path("");
        }

        @Step("Updating booking Id: {0} with firstname: {1}, lastname: {2}")
        public ValidatableResponse updateBooking(int bookingId,
                                                 String firstname,
                                                 String lastname,
                                                 int totalprice,
                                                 boolean depositpaid,
                                                 String checkin,
                                                 String checkout,
                                                 String additionalneeds) {

//            BookingPojo.BookingDates dates = new BookingPojo.BookingDates();
//            dates.setCheckin(checkin);
//            dates.setCheckout(checkout);

            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstName(firstname);
            bookingPojo.setLastName(lastname);
            bookingPojo.setTotalPrice(totalprice);
            bookingPojo.setDepositPaid(depositpaid);
//            bookingPojo.setBookingdates(dates);
            bookingPojo.setAdditionalNeeds(additionalneeds);

            return SerenityRest.given()
                    .pathParam("bookingId", bookingId)
                    .header("Content-Type", "application/json")
                    .when()
                    .body(bookingPojo)
                    .put(EndPoints.UPDATE_BOOKING_BY_ID)
                    .then();
        }

        @Step("Deleting booking with bookingId: {0}")
        public ValidatableResponse deleteBooking(int bookingId) {

            return SerenityRest.given()
                    .pathParam("bookingId", bookingId)
                    .when()
                    .delete(EndPoints.DELETE_BOOKING_BY_ID)
                    .then();
        }

        @Step("Getting all bookings information")
        public ValidatableResponse getAllBookings(int bookingId) {
            return SerenityRest.given()
                    .when()
                    .get(EndPoints.GET_ALL_BOOKINGS)
                    .then();
        }
    }

