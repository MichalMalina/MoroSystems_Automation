package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * API Test Class for MoroSystems
 * Backend: https://github.com/morosystems/todo-be
 * TODO Add Allure reporting and logging to the tests - currently only logs to console !!!
 */
public class MoroSystemsApiTests {
    private static final Logger logger = LoggerFactory.getLogger(MoroSystemsApiTests.class);

    private static final String BASE_URL = "http://localhost:8080";
    private static final String API_ENDPOINT = "/tasks";

    private Gson gson;
    private String createdTaskId;

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        gson = new Gson();
    }

    /**
     * Test Case 1: Retrieve list of tasks
     * GET /tasks → 200, JSON array
     */
    @Test(priority = 1, description = "Retrieve list of tasks")
    public void testGetUserList() {
        Response response = given()
                .when()
                .get(API_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();

        String body = response.getBody().asString();
        logger.info("Response body: " + body);
        logger.info("Successfully retrieved task list");
    }

    /**
     * Test Case 2: Create a new task
     * POST /tasks with {"text": "..."} → 200, task object with id
     */
    @Test(priority = 2, description = "Create a new task")
    public void testCreateNewUser() {
        JsonObject taskJson = new JsonObject();
        taskJson.addProperty("text", "Automation Tester task");

        String requestBody = taskJson.toString();
        logger.info("Request body: " + requestBody);

        Response response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post(API_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();

        String responseBody = response.getBody().asString();
        logger.info("Response body: " + responseBody);

        try {
            JsonObject responseJson = gson.fromJson(responseBody, JsonObject.class);
            if (responseJson.has("id")) {
                createdTaskId = responseJson.get("id").getAsString();
                logger.info("Created task ID: " + createdTaskId);
            }
        } catch (Exception e) {
            logger.warn("Could not extract task ID from response", e);
        }

        logger.info("Successfully created new task");
    }

    /**
     * Test Case 3: Update task text
     * POST /tasks/{id} with {"text": "..."} → 200, updated task object
     */
    @Test(priority = 3, description = "Update task text", dependsOnMethods = "testCreateNewUser")
    public void testUpdateUserInformation() {
        JsonObject taskJson = new JsonObject();
        taskJson.addProperty("text", "Updated automation task");

        String requestBody = taskJson.toString();
        logger.info("Request body: " + requestBody);

        Response response = given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post(API_ENDPOINT + "/" + createdTaskId)
                .then()
                .statusCode(200)
                .extract()
                .response();

        logger.info("Response body: " + response.getBody().asString());
        logger.info("Successfully updated task");
    }

    /**
     * Test Case 4: Delete a task
     * DELETE /tasks/{id} → 200
     */
    @Test(priority = 4, description = "Delete a task", dependsOnMethods = "testUpdateUserInformation")
    public void testDeleteUser() {
        Response response = given()
                .when()
                .delete(API_ENDPOINT + "/" + createdTaskId)
                .then()
                .statusCode(200)
                .extract()
                .response();

        logger.info("Response status code: " + response.getStatusCode());
        logger.info("Successfully deleted task");
    }

    /**
     * Test Case 5: Verify deleted task is no longer in the task list
     * GET /tasks → task with createdTaskId must be absent
     */
    @Test(priority = 5, description = "Verify deleted task is no longer available", dependsOnMethods = "testDeleteUser")
    public void testVerifyUserDeleted() {
        Response response = given()
                .when()
                .get(API_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();

        String body = response.getBody().asString();
        JsonArray tasks = gson.fromJson(body, JsonArray.class);

        boolean taskStillExists = tasks.asList().stream()
                .map(el -> gson.fromJson(el.toString(), JsonObject.class))
                .anyMatch(task -> createdTaskId.equals(task.get("id").getAsString()));

        Assert.assertFalse(taskStillExists, "Deleted task should not appear in task list");
        logger.info("Successfully verified task deletion");
    }

    /**
     * Test Case 6: Verify API response content type is JSON
     * GET /tasks → Content-Type: application/json
     */
    @Test(priority = 6, description = "Verify API response content type")
    public void testResponseContentType() {
        Response response = given()
                .when()
                .get(API_ENDPOINT)
                .then()
                .contentType("application/json")
                .extract()
                .response();

        logger.info("Response content type: " + response.getContentType());

        logger.info("Successfully verified response content type");
    }
}
