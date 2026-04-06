package com.foodtech.automation.utils;

import com.foodtech.automation.abilities.CallAnApi;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;

public final class ApiRequestExecutor {

    private ApiRequestExecutor() {}

    public static Response get(Actor actor, String path, String title) {
        CallAnApi callAnApi = actor.abilityTo(CallAnApi.class);
        Response response = RestAssured.given()
            .baseUri(callAnApi.baseUrl())
            .accept(ContentType.JSON)
            .contentType(ContentType.JSON)
            .get(path)
            .andReturn();
        Serenity.recordReportData()
            .withTitle(title)
            .andContents("Endpoint: " + path + "\nStatus: " + response.statusCode() + "\nBody:\n" + response.asPrettyString());
        return response;
    }
}
