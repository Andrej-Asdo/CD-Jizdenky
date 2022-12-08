package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.service.TicketService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TicketModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;

@Controller
@RequestMapping("/tickets")
public class TicketController {
    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public String getAll(Model model) {
        Collection<TicketDto> tickets = ticketService.readAll();
        model.addAttribute("tickets", tickets);
        return "tickets/index";
    }

    @GetMapping("/add")
    public String addTicket(Model model) {
        model.addAttribute("ticketModel", new TicketModel());
        return "tickets/add";
    }

    @PostMapping("/add")
    public String addTicketSubmit(@ModelAttribute TicketModel data, Model model) {
        try {
            TicketDto ticket = ticketService.create(data);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "New ticket successfully created with ID: " + ticket.getTicketNumber());
            model.addAttribute("ticketModel", ticket);
        }
        catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("customerModel", data);
        }
        return "tickets/add";
    }
}
