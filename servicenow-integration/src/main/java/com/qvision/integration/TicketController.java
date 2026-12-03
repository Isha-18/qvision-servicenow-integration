package com.qvision.integration;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final MockServiceNowService service;

    public TicketController(MockServiceNowService service) {
        this.service = service;
    }

    @PostMapping
    public Ticket createTicket(@RequestBody CreateTicketRequest request) {

        return service.createTicket(
                request.shortDescription(),
                request.description(),
                request.severity()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicket(@PathVariable String id) {

        Ticket ticket = service.getTicket(id);

        if (ticket == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ticket);
    }

    public record CreateTicketRequest(
            String shortDescription,
            String description,
            String severity
    ) {}
}