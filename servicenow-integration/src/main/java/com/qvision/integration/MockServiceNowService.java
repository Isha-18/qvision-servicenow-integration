package com.qvision.integration;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class MockServiceNowService {

    private final Map<String, Ticket> tickets = new HashMap<>();

    private int ticketCounter = 1000;

    public Ticket createTicket(String shortDescription,
                               String description,
                               String severity) {

        String ticketId = "INC" + (++ticketCounter);

        Ticket ticket = new Ticket(
                ticketId,
                shortDescription,
                description,
                severity,
                "OPEN"
        );

        tickets.put(ticketId, ticket);

        return ticket;
    }

    public Ticket getTicket(String ticketId) {
        return tickets.get(ticketId);
    }
}