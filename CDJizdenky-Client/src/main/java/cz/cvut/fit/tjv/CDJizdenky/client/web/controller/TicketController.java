package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.service.TicketService;
import cz.cvut.fit.tjv.CDJizdenky.client.service.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TicketModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TrainModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Controller
@RequestMapping("/tickets")
public class TicketController {
    private TicketService ticketService;
    private TrainService trainService;

    public TicketController(TicketService ticketService, TrainService trainService) {
        this.ticketService = ticketService;
        this.trainService = trainService;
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

    @GetMapping("/edit")
    public String editTicket(@RequestParam(value = "id", required = true) Long id, Model model){
        ticketService.setCurrentTicket(id);
        if(ticketService.isCurrentTicketSet())
        {
            var ticket = ticketService.readOne();
            var trains = trainService.readAll();
            model.addAttribute("ticketModel", ticket.get());
            model.addAttribute("trains", trains);
        }
        else
        {
            model.addAttribute("errorMessage", "Ticket does not exist!");
            model.addAttribute("success", false);
        }
        return "tickets/edit";
    }

    @PostMapping("/edit")
    public String editTicketSubmit(@RequestParam(value = "id", required = true) Long id, @ModelAttribute TicketModel data, Model model)
    {
        ticketService.setCurrentTicket(id);
        if(ticketService.isCurrentTicketSet())
        {
            var ticket = ticketService.readOne().get();
            ticket.setTravelClass(data.getTravelClass());
            ticket.setValidity(data.getValidity());
            ticket.setPrice(data.getPrice());
            ticket.setStartStation(data.getStartStation());
            ticket.setEndStation(data.getEndStation());
            ticket.setTrains(data.getTrains());
            var trains = trainService.readAll();
            model.addAttribute("ticketModel", ticket);
            model.addAttribute("trains", trains);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "Ticket " + id + " successfully updated!");
            ticketService.update(ticket);
        }
        else
        {
            model.addAttribute("errorMessage", "Ticket does not exist!");
            model.addAttribute("success", false);
        }
        return "tickets/edit";
    }

    @GetMapping("/delete")
    public String deleteTicket(@RequestParam(value = "id", required = true) Long id, @ModelAttribute TicketModel data, Model model){
        ticketService.setCurrentTicket(id);
        if(ticketService.isCurrentTicketSet())
        {
            ticketService.deleteOne();
            model.addAttribute("deleted", true);
        }
        return getAll(model);
    }
}
