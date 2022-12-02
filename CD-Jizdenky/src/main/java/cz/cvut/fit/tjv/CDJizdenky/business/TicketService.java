package cz.cvut.fit.tjv.CDJizdenky.business;

import cz.cvut.fit.tjv.CDJizdenky.dao.TicketRepository;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.TicketJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.stereotype.Service;

/**
 * Business logic operations related to a ticket.
 */
@Service
public class TicketService extends AbstractCrudService<Ticket,Long> {
    public TicketService(TicketJpaRepository ticketRepository){
        super(ticketRepository);
    }
}
