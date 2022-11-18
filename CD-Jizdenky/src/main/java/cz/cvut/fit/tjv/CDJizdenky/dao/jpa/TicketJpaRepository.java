package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.dao.TicketRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface TicketJpaRepository extends TicketRepository, JpaRepository<Ticket, Long> {
    @Override
    Collection<Ticket> findAllByCustomer(Long id);

    @Override
    Collection<Ticket> findAllByTrain(Long trainNumber);
}
