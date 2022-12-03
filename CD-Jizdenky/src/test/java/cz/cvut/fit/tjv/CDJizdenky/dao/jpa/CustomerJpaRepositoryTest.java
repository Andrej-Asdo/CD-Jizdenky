package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;


import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Date;

@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CustomerJpaRepositoryTest {
    @Autowired
    private CustomerJpaRepository customerJpaRepository;

    @Autowired
    private TicketJpaRepository ticketJpaRepository;

    @Autowired
    private TrainJpaRepository trainJpaRepository;

    // Create customers
    Customer c1 = new Customer(1L, "Jan", "Spurny", new Date(2001,2,10), false);
    Customer c2 = new Customer(2L, "Jitka", "Franzova", new Date(2005,5,25), true);

    // Create trains
    Train tr1 = new Train(1L, "Osobni", "Praha hl.n.", "Pardubice hl.n.");
    Train tr2 = new Train(2L, "Zapadni expres", "Praha-Smichov", "Plzen hl.n.");
    Train tr3 = new Train(3L, "Pendolino Kosican", "Usti n. Labem hl.n.", "Kosice");

    // Create some tickets for the customer
    Ticket t1 = new Ticket(1L, 1, new Date(2022,12,20), 500, "Smichov", "Praha", c1);
    Ticket t2 = new Ticket(2L, 1, new Date(2022,10,15), 700, "Ostrava", "Praha", c1);
    Ticket t3 = new Ticket(3L, 1, new Date(2022,05,01), 800, "Olomouc", "Pardubice", c1);
    Ticket t4 = new Ticket(4L, 1, new Date(2022,02,06), 400, "Usti", "Plzen", c1);

    @Test
    void insertCustomers()
    {
        customerJpaRepository.save(c1);
        customerJpaRepository.save(c2);

        var ret = customerJpaRepository.findAll();
        Assertions.assertEquals("Jan", ret.get(0).getFirstName());
        Assertions.assertEquals("Jitka", ret.get(1).getFirstName());

        Assertions.assertEquals(ret.size(), 2);

    }

    @Test
    void insertTrains()
    {


        // Save trains
        trainJpaRepository.save(tr1);
        trainJpaRepository.save(tr2);
        trainJpaRepository.save(tr3);

        // Assert the trains are in the DB and correct
        var ret = trainJpaRepository.findAll();
        Assertions.assertEquals(3, ret.size());
        Assertions.assertEquals("Pendolino Kosican", ret.get(2).getType());
        Assertions.assertEquals("Praha hl.n.", ret.get(0).getInitialStation());
        Assertions.assertEquals("Plzen hl.n.", ret.get(1).getFinalStation());
    }

    @Test
    void insertTickets()
    {
        // Save the customers
        customerJpaRepository.save(c1);

        // Save the tickets
        ticketJpaRepository.save(t1);
        ticketJpaRepository.save(t2);
        ticketJpaRepository.save(t3);
        ticketJpaRepository.save(t4);

        // Assert the tickets are valid and in the DB
        var ret = ticketJpaRepository.findAll();
        Assertions.assertEquals(4, ret.size());
        Assertions.assertEquals(1, ret.get(0).getTravelClass());
        Assertions.assertEquals("Usti", ret.get(3).getStartStation());
        Assertions.assertEquals(700, ret.get(1).getPrice());

    }

    @Test
    void AddTrainsToATicket()
    {

        t1.addTrain(tr1);
        t1.addTrain(tr2);

        // Save trains
        trainJpaRepository.save(tr1);
        trainJpaRepository.save(tr2);

        // Save customer
        customerJpaRepository.save(c1);

        // Save ticket
        ticketJpaRepository.save(t1);

        var ticket = ticketJpaRepository.getById(1L);
        Assertions.assertEquals(2, ticket.getTrains().size());
    }

    @Test
    void queryTicketsByTrain()
    {
        t1.addTrain(tr1);
        t2.addTrain(tr1);

        // Save trains
        trainJpaRepository.save(tr1);

        // Save customer
        customerJpaRepository.save(c1);

        // Save ticket
        ticketJpaRepository.save(t1);
        ticketJpaRepository.save(t2);


        var ret = ticketJpaRepository.findAllByTrains(tr1);
        Assertions.assertEquals(2, ret.size());
        Assertions.assertTrue(ret.contains(t1));
        Assertions.assertTrue(ret.contains(t2));
    }

}
