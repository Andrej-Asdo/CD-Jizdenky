package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.dao.TicketRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface TicketJpaRepository extends JpaRepository<Ticket, Long> {

    Collection<Ticket> findAllByTravellingCustomer(Customer travellingCustomer);

    @Query("select ti from Ticket ti join Train tr where :train_id in ti.trains")
    Collection<Ticket> findAllByTrain(@Param("train_id") Long train_id);
}
