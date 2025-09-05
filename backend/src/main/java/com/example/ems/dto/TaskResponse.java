
package com.example.ems.dto;

public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private String status;
    private Long assignedTo;
    private String assignedToName;

    public TaskResponse() {}

    public TaskResponse(Long id, String title, String description, String status, Long assignedTo, String assignedToName) {
        this.id = id; this.title = title; this.description = description; this.status = status; this.assignedTo = assignedTo; this.assignedToName = assignedToName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getAssignedTo() { return assignedTo; }
    public void setAssignedTo(Long assignedTo) { this.assignedTo = assignedTo; }
    public String getAssignedToName() { return assignedToName; }
    public void setAssignedToName(String assignedToName) { this.assignedToName = assignedToName; }
}
