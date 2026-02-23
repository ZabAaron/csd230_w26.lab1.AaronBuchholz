package csd230.lab1.Controllers;

import csd230.lab1.entities.TicketEntity;
import csd230.lab1.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Tickets", description = "Web interface for ticket management")
@Controller
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository;

    @Operation(summary = "Get all tickets", description = "Returns the HTML view of the ticket list")
    @GetMapping
    public String getAllTickets(Model model) {
        model.addAttribute("tickets", ticketRepository.findAll());
        return "ticketList";
    }

    @GetMapping("/{id}")
    public String getTicketById(@PathVariable Long id, Model model) {
        TicketEntity ticket = ticketRepository.findById(id).orElse(null);
        model.addAttribute("ticket", ticket);
        return "ticketDetails";
    }

    @GetMapping("/add")
    public String addTicketForm(Model model) {
        model.addAttribute("ticket", new TicketEntity());
        return "addTicket";
    }

    @PostMapping("/add")
    public String addTicket(@ModelAttribute TicketEntity ticket) {
        ticketRepository.save(ticket);
        return "redirect:/tickets";
    }

    @GetMapping("/edit/{id}")
    public String editTicketForm(@PathVariable Long id, Model model) {
        TicketEntity ticket = ticketRepository.findById(id).orElse(null);
        model.addAttribute("ticket", ticket);
        return "editTicket";
    }

    @PostMapping("/edit/{id}")
    public String editTicket(@PathVariable Long id, @ModelAttribute TicketEntity updatedTicket) {
        TicketEntity existingTicket = ticketRepository.findById(id).orElse(null);
        if (existingTicket != null) {
            existingTicket.setDescription(updatedTicket.getDescription());
            existingTicket.setPrice(updatedTicket.getPrice());
            ticketRepository.save(existingTicket);
        }
        return "redirect:/tickets";
    }

    @GetMapping("/delete/{id}")
    public String deleteTicket(@PathVariable Long id) {
        ticketRepository.deleteById(id);
        return "redirect:/tickets";
    }
}