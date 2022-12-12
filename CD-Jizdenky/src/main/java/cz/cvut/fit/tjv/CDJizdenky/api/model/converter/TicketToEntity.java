package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.InvalidParamException;
import cz.cvut.fit.tjv.CDJizdenky.api.model.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.business.TicketService;
import cz.cvut.fit.tjv.CDJizdenky.business.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.CustomerJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

@Component
public class TicketToEntity implements Function<TicketDto, Ticket> {
    @Autowired
    private CustomerService customerService;

    @Autowired
    private TrainService trainService;
    @Override
    public Ticket apply(TicketDto ticketDto) {
        Optional<Customer> c = customerService.readById(ticketDto.getCustomerId());
        if(c.isEmpty())
            throw new InvalidParamException("Customer does not exist!");
        // Add trains to the ticket
        Set<Train> trains = new HashSet<>();
        for(var trainNumber : ticketDto.getTrains())
        {
            Optional<Train> t = trainService.readById(trainNumber);
            if(t.isPresent())
                trains.add(t.get());
        }
        // Create throw exception
        return new Ticket(ticketDto.getTicketNumber(),ticketDto.getTravelClass(), ticketDto.getValidity(), ticketDto.getPrice(), ticketDto.getStartStation(), ticketDto.getEndStation(), c.get(), trains );
    }
}
