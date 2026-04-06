package com.foodtech.automation.utils;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

public final class JsonSupport {

    private static final ObjectMapper MAPPER = new ObjectMapper()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private JsonSupport() {}

    public static <T> T readBody(Response response, Class<T> type) {
        try { return MAPPER.readValue(response.asString(), type); }
        catch (Exception e) { throw new AssertionError("Cannot parse response body: " + e.getMessage(), e); }
    }

    public static String toJson(Object obj) {
        if (obj == null) return "(empty)";
        try { return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj); }
        catch (Exception e) { return obj.toString(); }
    }
}
