package com.example.ticket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
@RestController
public class TicketApplication {
    private final List<Map<String, String>> tickets = new ArrayList<>();

    public static void main(String[] args) {
        SpringApplication.run(TicketApplication.class, args);
    }

    @PostMapping("/add")
    public String addTicket(@RequestBody Map<String, String> ticket) {
        tickets.add(ticket);
        return "Ticket Booked Successfully";
    }

    @GetMapping("/tickets")
    public List<Map<String, String>> viewAllTickets() {
        return tickets;
    }

    @GetMapping("/ticket/{id}")
    public Map<String, String> viewTicket(@PathVariable String id) {
        for (Map<String, String> ticket : tickets) {
            if (id.equals(ticket.get("id"))) return ticket;
        }
        return Collections.emptyMap();
    }
}
