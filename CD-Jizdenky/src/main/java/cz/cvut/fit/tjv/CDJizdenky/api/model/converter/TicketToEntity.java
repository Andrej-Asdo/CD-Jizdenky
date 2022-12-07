package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.CustomerJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.function.Function;

@Component
public class TicketToEntity implements Function<TicketDto, Ticket> {
    @Autowired
    private CustomerService customerService;
    @Override
    public Ticket apply(TicketDto ticketDto) {
        Optional<Customer> c = customerService.readById(ticketDto.getCustomerId());
        // Create throw exception
        return new Ticket(ticketDto.getTicketNumber(),ticketDto.getTravelClass(), ticketDto.getValidity(), ticketDto.getPrice(), ticketDto.getStartStation(), ticketDto.getEndStation(), c.get() );
    }
}
