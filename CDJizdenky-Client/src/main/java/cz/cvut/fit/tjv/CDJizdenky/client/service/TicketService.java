package cz.cvut.fit.tjv.CDJizdenky.client.service;

import cz.cvut.fit.tjv.CDJizdenky.client.api_client.TicketClient;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.Optional;
import java.util.Set;

@Service
public class TicketService {
    private TicketClient ticketClient;
    private boolean currentTicketSet;

    public TicketService(TicketClient ticketClient) {
        this.ticketClient = ticketClient;
    }

    public TicketDto create(TicketDto e) {
        return ticketClient.create(e);
    }

    public Collection<TicketDto> readAll() {
        return ticketClient.readAll();
    }

    public void setCurrentTicket(long id) {
        currentTicketSet = true;
        ticketClient.setCurrentTicket(id);
    }

    public boolean isCurrentTicketSet() {
        return currentTicketSet;
    }

    public Optional<TicketDto> readOne() {
        return ticketClient.readOne();
    }

    public void update(TicketDto e) {
        ticketClient.updateOne(e);
    }

    public void update(Integer travelClass, Date validity, Integer price, String startStation, String endStation, Long customerId, Set<Long> trains) {
        var cur = ticketClient.readOne();
        if (cur.isPresent()) {
            var ticket = cur.get();
            ticket.setTravelClass(travelClass);
            ticket.setValidity(validity);
            ticket.setPrice(price);
            ticket.setStartStation(startStation);
            ticket.setEndStation(endStation);
            //ticket.setCustomerId(customerId);
            ticket.setTrains(trains);
            update(ticket);
        }
    }

    public void deleteOne() {
        ticketClient.deleteOne();
        currentTicketSet = false;
    }
}
