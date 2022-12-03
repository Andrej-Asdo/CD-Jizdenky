package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
public class CustomerControllerTest {
    @Autowired
    private CustomerController customerController;

    @Autowired
    private CustomerService customerService;

    @Test
    public void readByIdTest()
    {
        Customer testCustomer = new Customer("Jan", "Zvolensky",new Date(1980,2,10), false);
        var saved = customerService.create(testCustomer);

        var ret = customerController.readById(saved.getID());
        Assertions.assertNotNull(ret);
        Assertions.assertEquals("Jan", ret.getFirstName());

    }
}
