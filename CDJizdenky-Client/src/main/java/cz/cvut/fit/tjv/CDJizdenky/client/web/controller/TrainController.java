package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TrainDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.service.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TrainModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
}
