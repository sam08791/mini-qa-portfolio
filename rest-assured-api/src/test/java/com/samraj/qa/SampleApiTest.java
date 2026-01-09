
package com.samraj.qa;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class SampleApiTest {
  @Test
  void getPublicApi() {
    given().
    when().get("https://httpbin.org/json").
    then().statusCode(200).body("slideshow.author", notNullValue());
  }
}
