package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TrainDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.service.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TrainModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Controller
@RequestMapping("/trains")
public class TrainController {
    private TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping
    public String getAll(Model model) {
        Collection<TrainDto> trains = trainService.readAll();
        model.addAttribute("trains", trains);
        return "trains/index";
    }

    @GetMapping("/add")
    public String addTrain(Model model) {
        model.addAttribute("trainModel", new TrainModel());
        return "trains/add";
    }

    @PostMapping("/add")
    public String addTrainSubmit(@ModelAttribute TrainModel data, Model model) {
        try {
            TrainDto train = trainService.create(data);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "New train successfully created with ID: " + train.getTrainNumber());
            model.addAttribute("customerModel", train);
        }
        catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("customerModel", data);
        }
        return "trains/add";
    }

    @GetMapping("/edit")
    public String editTrain(@RequestParam(value = "id", required = true) Long id, Model model){
        trainService.setCurrentTrain(id);
        if(trainService.isCurrentTrainSet())
        {
            var train = trainService.readOne();
            model.addAttribute("trainModel", train.get());
        }
        else
        {
            model.addAttribute("errorMessage", "Train does not exist!");
            model.addAttribute("success", false);
        }
        return "trains/edit";
    }

    @PostMapping("/edit")
    public String editTrainSubmit(@RequestParam(value = "id", required = true) Long id, @ModelAttribute TrainModel data, Model model)
    {
        trainService.setCurrentTrain(id);
        if(trainService.isCurrentTrainSet())
        {
            var train = trainService.readOne().get();
            train.setType(data.getType());
            train.setFinalStation(data.getFinalStation());
            train.setInitialStation(data.getInitialStation());
            model.addAttribute("trainModel", train);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "Train " + id + " successfully updated!");
            trainService.update(train);
        }
        else
        {
            model.addAttribute("errorMessage", "Train does not exist!");
            model.addAttribute("success", false);
        }
        return "trains/edit";
    }

    @GetMapping("/delete")
    public String deleteTrain(@RequestParam(value = "id", required = true) Long id, @ModelAttribute TrainModel data, Model model){
        trainService.setCurrentTrain(id);
        if(trainService.isCurrentTrainSet())
        {
            trainService.deleteOne();
            model.addAttribute("deleted", true);
        }
        return getAll(model);
    }

    @GetMapping("/tickets/{id}")
    public String getTicketsByTrain(@PathVariable Long id, Model model) {
        Collection<TicketDto> tickets = trainService.readAllTrainTickets(id);
        model.addAttribute("tickets", tickets);
        model.addAttribute("trainID", id);
        return "trains/bind-tickets";
    }
}
