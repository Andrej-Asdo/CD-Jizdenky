package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Date;
import java.util.Optional;

@WebMvcTest
public class CustomerAPITest {
    @Autowired
    MockMvc mockMvc;

    @MockBean
    CustomerService customerService;

    @Test
    public void testCreate() throws Exception {
        Customer testCustomer = new Customer(10L,"Elena", "Zaborska",new Date(1945,6,18), true);
        Mockito.when(customerService.readById(10L)).thenReturn(Optional.of(testCustomer));

        mockMvc.perform(MockMvcRequestBuilders.post("/customers").content("{ \"firstName\" : \"Elena\" \n \"lastName\" : \"Zaborska\" \n \"Date\" : \"1945.6.18\" \n \"Discount\" : true  }"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
