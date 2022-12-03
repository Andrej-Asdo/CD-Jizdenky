package cz.cvut.fit.tjv.CDJizdenky.dao;

import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;

import java.util.Collection;

public interface TicketRepository extends CrudRepository<Ticket, Long> {
    Collection<Ticket> findAllByTravellingCustomerID(Long id);

    Collection<Ticket> findAllByTrain(Long trainNumber);
}
