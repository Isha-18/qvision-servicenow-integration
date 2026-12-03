package com.qvision.integration;

public class Ticket {

    private String ticketId;
    private String shortDescription;
    private String description;
    private String severity;
    private String status;

    public Ticket(String ticketId, String shortDescription,
                  String description, String severity, String status) {
        this.ticketId = ticketId;
        this.shortDescription = shortDescription;
        this.description = description;
        this.severity = severity;
        this.status = status;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }
}