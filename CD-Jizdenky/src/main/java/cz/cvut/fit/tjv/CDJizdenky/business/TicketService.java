package cz.cvut.fit.tjv.CDJizdenky.business;

import cz.cvut.fit.tjv.CDJizdenky.dao.TicketRepository;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.TicketJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * Business logic operations related to a ticket.
 */
@Service
public class TicketService extends AbstractCrudService<Ticket,Long> {
    @Autowired
    private TrainService trainService;
    public TicketService(TicketJpaRepository ticketRepository){
        super(ticketRepository);
    }

    public Collection<Ticket> readAllByTrainId(Long trainId){
        var train = trainService.readById(trainId);
        var tickets = ((TicketJpaRepository)repository).findAllByTrains(train.get());
        return tickets;
    }
}
