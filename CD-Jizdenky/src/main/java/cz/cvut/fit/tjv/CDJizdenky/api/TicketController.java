package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.TicketToDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.TicketToEntity;
import cz.cvut.fit.tjv.CDJizdenky.business.AbstractCrudService;
import cz.cvut.fit.tjv.CDJizdenky.business.TicketService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/tickets")
public class TicketController extends AbstractCrudController<Ticket, TicketDto, Long> {
    public TicketController(TicketService service, TicketToDto toDtoConverter, TicketToEntity toEntityConverter) {
        super(service, toDtoConverter, toEntityConverter);
    }

    @GetMapping("/train/{id}")
    public Collection<TicketDto>  getTicketsByTrain(@PathVariable Long id)
    {
        var tickets = ((TicketService)service).readAllByTrainId(id);
        return StreamSupport.stream(tickets.spliterator(), false).map(toDtoConverter).collect(Collectors.toList());
    }
}
