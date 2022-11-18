package cz.cvut.fit.tjv.CDJizdenky.business;

import cz.cvut.fit.tjv.CDJizdenky.dao.CustomerRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.springframework.stereotype.Service;

/**
 * Business logic operation related to the Customer domain type.
 */
@Service
public class CustomerService extends AbstractCrudService<Customer,Long> {
    public CustomerService(CustomerRepository customerRepository){
        super(customerRepository);
    }
}
