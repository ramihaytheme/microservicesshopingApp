package tp.upf.microservices.produitservice;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.springframework.stereotype.Service;
import org.testcontainers.mongodb.MongoDBContainer;



@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProduitserviceApplicationTests {
@ServiceConnection
    static MongoDBContainer mongoDBContainer=new MongoDBContainer("mongo:7.0.5");

    @LocalServerPort
    private Integer port ;
    @BeforeEach
void setup(){
    RestAssured.baseURI="http://localhost";
    RestAssured.port=port;


}
static {
        mongoDBContainer.start();
}

    @Test
    void contextLoads() {


        String requestBody= """
                {
                
                "name": "Logitech MX Master 3S",
                "description": "Advanced wireless mouse for productivity",
                "price": 120
                }
                
                """;
        RestAssured.given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/product")
                .then()
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("name", Matchers.equalTo("Logitech MX Master 3S"))
                .body("description", Matchers.equalTo("Advanced wireless mouse for productivity"))
                .body("price",Matchers.equalTo(120));
    }

}
