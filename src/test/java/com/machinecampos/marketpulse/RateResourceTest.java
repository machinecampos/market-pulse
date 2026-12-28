package com.machinecampos.marketpulse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasKey;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class RateResourceTest {

    @Test
    void listsSampleRates() {
        given()
                .when().get("/api/rates")
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(1))
                .body("[0]", hasKey("symbol"))
                .body("[0]", hasKey("value"));
    }
}
