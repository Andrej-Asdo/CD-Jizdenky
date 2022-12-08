package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class TicketToDto implements Function<Ticket, TicketDto> {
    @Override
    public TicketDto apply(Ticket ticket) {
        TicketDto ret = new TicketDto();
        ret.setTicketNumber(ticket.getID());
        ret.setTravelClass(ticket.getTravelClass());
        ret.setPrice(ticket.getPrice());
        ret.setValidity(ticket.getValidity());
        ret.setStartStation(ticket.getStartStation());
        ret.setEndStation(ticket.getEndStation());
        ret.setCustomerId(ticket.getTravellingCustomer().getID());
        for(var train : ticket.getTrains())
        {
            ret.addTrain(train.getID());
        }
        return null;
    }
}
