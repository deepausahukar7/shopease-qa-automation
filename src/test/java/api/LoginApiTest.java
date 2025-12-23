package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest {

    @Test
    public void loginApiTest() {
        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body("{\"email\":\"eve.holt@reqres.in\",\"password\":\"cityslicka\"}")
                .post("https://reqres.in/api/login");

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
