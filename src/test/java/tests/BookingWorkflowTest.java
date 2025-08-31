package tests;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import io.restassured.response.Response;
import utils.ApiClient;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookingWorkflowTest {
    static ApiClient client;
    static int bookingId;
    static String token;
    static Map<String, Object> bookingData;

    @BeforeAll
    static void setup() {
        client = new ApiClient();
        bookingData = new HashMap<>();
        bookingData.put("firstname", "Jim");
        bookingData.put("lastname", "Brown");
        bookingData.put("totalprice", 111);
        bookingData.put("depositpaid", true);
        Map<String, String> dates = new HashMap<>();
        dates.put("checkin", "2023-01-01");
        dates.put("checkout", "2023-01-02");
        bookingData.put("bookingdates", dates);
        bookingData.put("additionalneeds", "Breakfast");
    }

    @Test
    @Order(1)
    void testCreateBooking() {
        Response response = client.post("/booking", bookingData);
        assertEquals(200, response.statusCode());
        bookingId = response.jsonPath().getInt("bookingid");
        assertTrue(bookingId > 0);
    }

    @Test
    @Order(2)
    void testGetBooking() {
        Response response = client.get("/booking/" + bookingId);
        assertEquals(200, response.statusCode());
        assertEquals("Jim", response.jsonPath().getString("firstname"));
    }

    @Test
    @Order(3)
    void testUpdateBooking() {
        // Get token
        Map<String, String> creds = new HashMap<>();
        creds.put("username", "admin");
        creds.put("password", "password123");
        Response auth = client.post("/auth", creds);
        token = auth.jsonPath().getString("token");
        assertNotNull(token);
        // Update
        Map<String, Object> updated = new HashMap<>(bookingData);
        updated.put("firstname", "John");
        Response response = client.put("/booking/" + bookingId, updated, token);
        assertEquals(200, response.statusCode());
        assertEquals("John", response.jsonPath().getString("firstname"));
    }

    @Test
    @Order(4)
    void testDeleteBooking() {
        Response response = client.delete("/booking/" + bookingId, token);
        assertEquals(201, response.statusCode());
        // Confirm deletion
        Response getResp = client.get("/booking/" + bookingId);
        assertEquals(404, getResp.statusCode());
    }
}
