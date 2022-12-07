package cz.cvut.fit.tjv.CDJizdenky.business;

import cz.cvut.fit.tjv.CDJizdenky.ApiMain;
import cz.cvut.fit.tjv.CDJizdenky.dao.TicketRepository;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.TicketJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Date;
import java.util.Optional;

@SpringBootTest(classes = ApiMain.class)
public class CustomerServiceTest {
    @MockBean
    private CustomerService customerService;

    @MockBean
    private TicketJpaRepository ticketRepository;

    @Autowired
    private TicketService ticketService;

    @Test
    void buyTicket()
    {
        var c1 = new Customer(1L, "Jan", "Spurny", new Date(2001,2,10), false);
        var t1 = new Ticket(5L, 1, new Date(2022,12,20), 500, "Kolinany", "Praha", c1);

        Mockito.when(customerService.readById(c1.getID())).thenReturn(Optional.of(c1));
        Mockito.when(ticketRepository.findById(t1.getID())).thenReturn(Optional.of(t1));
        Mockito.when(ticketRepository.existsById(5L)).thenReturn(true);

        ticketService.update(t1);

        Mockito.verify(ticketRepository, Mockito.times(1)).save(t1);
        Assertions.assertEquals(c1, ticketService.readById(5L).get().getTravellingCustomer());
    }
}
