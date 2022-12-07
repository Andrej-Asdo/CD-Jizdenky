package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class CustomerToDto implements Function<Customer, CustomerDto> {

    @Override
    public CustomerDto apply(Customer customer) {
        CustomerDto ret = new CustomerDto();
        ret.setCustomerId(customer.getID());
        ret.setFirstName(customer.getFirstName());
        ret.setLastName(customer.getLastName());
        ret.setDiscount(customer.isDiscount());
        ret.setBirthDate(customer.getBirthDate());
        return ret;
    }
}
