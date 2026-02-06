package cz.cvut.fit.tjv.CDJizdenky.client.service;

import cz.cvut.fit.tjv.CDJizdenky.client.api_client.CustomerClient;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class CustomerService {
    private CustomerClient customerClient;
    private boolean currentCustomerSet;

    public CustomerService(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    public CustomerDto create(CustomerDto e) {
        return customerClient.create(e);
    }

    public Collection<CustomerDto> readAll() {
        return customerClient.readAll();
    }

    public void setCurrentCustomer(long id) {
        currentCustomerSet = true;
        customerClient.setCurrentCustomer(id);
    }

    public boolean isCurrentCustomerSet() {
        return currentCustomerSet;
    }

    public Optional<CustomerDto> readOne() {
        return customerClient.readOne();
    }

    public void update(CustomerDto e) {
        customerClient.updateOne(e);
    }

    public void update(String lastName, String firstName, boolean discount) {
        var cur = customerClient.readOne();
        if (cur.isPresent()) {
            var customer = cur.get();
            customer.setLastName(lastName);
            customer.setFirstName(firstName);
            customer.setDiscount(discount);
            update(customer);
        }
    }

    public void deleteOne() {
        customerClient.deleteOne();
        currentCustomerSet = false;
    }

}
