package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String getAll(Model model) {
        Collection<CustomerDto> customers = customerService.readAll();
        model.addAttribute("customers", customers);
        return "customers/index";
    }

    @GetMapping("/add")
    public String addPost(Model model) {
        model.addAttribute("customerModel", new CustomerModel());
        return "customers/add";
    }

    @PostMapping("/add")
    public String addCustomerSubmit(@ModelAttribute CustomerModel data, Model model) {
        try {
            CustomerDto customer = customerService.create(data);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "New customer successfully created with ID: " + customer.getCustomerId());
            model.addAttribute("customerModel", customer);
        }
        catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("customerModel", data);
        }
        return "customers/add";
    }



}
