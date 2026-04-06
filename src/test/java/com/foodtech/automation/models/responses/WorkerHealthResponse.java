package com.foodtech.automation.models.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkerHealthResponse {

    private String status;
    private Map<String, ComponentHealth> components;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Map<String, ComponentHealth> getComponents() { return components; }
    public void setComponents(Map<String, ComponentHealth> components) { this.components = components; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ComponentHealth {
        private String status;
        private Map<String, Object> details;

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Map<String, Object> getDetails() { return details; }
        public void setDetails(Map<String, Object> details) { this.details = details; }
    }
}
