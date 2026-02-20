package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
class StudentResourceTest {

    @Test
    void testCreateStudentSuccess() {
        // Testăm crearea unui student valid
        given()
                .contentType(ContentType.JSON)
                .body("""
                {
                  "name": "Alexia",
                  "email": "alexia@test.com",
                  "age": 20
                }
                """)
                .when().post("/students")
                .then()
                .statusCode(200) // Sau 201 dacă ai schimbat Response-ul
                .body("name", is("Alexia"))
                .body("email", is("alexia@test.com"))
                .body("id", notNullValue());
    }

    @Test
    void testCreateStudentValidationError() {
        // Testăm că primim 400 Bad Request dacă vârsta e prea mică (< 18)
        given()
                .contentType(ContentType.JSON)
                .body("""
                {
                  "name": "Alexia",
                  "email": "alexia@test.com",
                  "age": 15
                }
                """)
                .when().post("/students")
                .then()
                .statusCode(400); // Aici verificăm că validatorul funcționează
    }

    @Test
    void testGetAllStudents() {
        given()
                .when().get("/students")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }
}