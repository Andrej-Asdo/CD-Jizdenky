package cz.cvut.fit.tjv.CDJizdenky.client.web.controller;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.service.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.CustomerModel;
import cz.cvut.fit.tjv.CDJizdenky.client.web.model.TrainModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/edit")
    public String editCustomer(@RequestParam(value = "id", required = true) Long id, Model model){
        customerService.setCurrentCustomer(id);
        if(customerService.isCurrentCustomerSet())
        {
            var customer = customerService.readOne();
            model.addAttribute("customerModel", customer.get());
        }
        else
        {
            model.addAttribute("errorMessage", "Customer does not exist!");
            model.addAttribute("success", false);
        }
        return "customers/edit";
    }

    @PostMapping("/edit")
    public String editCustomerSubmit(@RequestParam(value = "id", required = true) Long id, @ModelAttribute CustomerModel data, Model model)
    {
        customerService.setCurrentCustomer(id);
        if(customerService.isCurrentCustomerSet())
        {
            var customer = customerService.readOne().get();
            customer.setDiscount(data.isDiscount());
            customer.setLastName(data.getLastName());
            customer.setFirstName(data.getFirstName());
            customer.setBirthDate(data.getBirthDate());
            model.addAttribute("customerModel", customer);
            model.addAttribute("success", true);
            model.addAttribute("successMessage", "Customer " + id + " successfully updated!");
            customerService.update(customer);
        }
        else
        {
            model.addAttribute("errorMessage", "Customer does not exist!");
            model.addAttribute("success", false);
        }
        return "customers/edit";
    }

    @GetMapping("/delete")
    public String deleteCustomer(@RequestParam(value = "id", required = true) Long id, @ModelAttribute CustomerModel data, Model model){
        customerService.setCurrentCustomer(id);
        if(customerService.isCurrentCustomerSet())
        {
            customerService.deleteOne();
            model.addAttribute("deleted", true);
        }
        return getAll(model);
    }
}
