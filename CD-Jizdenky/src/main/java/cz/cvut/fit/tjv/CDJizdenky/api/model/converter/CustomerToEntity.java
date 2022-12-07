package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class CustomerToEntity implements Function<CustomerDto, Customer> {

    @Override
    public Customer apply(CustomerDto customerDto) {
        return new Customer(customerDto.getCustomerId(), customerDto.getFirstName(), customerDto.getLastName(), customerDto.getBirthDate(), customerDto.isDiscount());
    }
}
