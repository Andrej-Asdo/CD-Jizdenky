package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.CustomerToDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.CustomerToEntity;
import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Date;
import java.util.Optional;

@WebMvcTest(CustomerController.class)
public class CustomerAPITest {
    @Autowired
    MockMvc mockMvc;

    @MockBean
    CustomerService customerService;

    @MockBean
    CustomerToDto customerToDto;

    @MockBean
    CustomerToEntity customerToEntity;

    @Test
    public void testCreate() throws Exception {
        // Try to save a new customer
        mockMvc.perform(MockMvcRequestBuilders.post("/customers").contentType(MediaType.APPLICATION_JSON).content("{\n\"firstName\" : \"Elena\", \n\"lastName\": \"Zaborska\", \"birthDate\": \"1945-06-18T22:00:00.000+00:00\", \"discount\": true\n}"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
