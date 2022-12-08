package cz.cvut.fit.tjv.CDJizdenky.client.api_client;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import org.glassfish.jersey.logging.LoggingFeature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.logging.Level;

@Component
public class TicketClient {
    private WebTarget ticketsEndpoint;
    private WebTarget singleEndpointTemplate;
    private WebTarget singleTicketEndpoint;

    public TicketClient(@Value("${server.url}") String apiUrl) {
        var c = ClientBuilder.newClient().register(LoggingFeature.builder().level(Level.ALL).build());
        ticketsEndpoint = c.target(apiUrl + "/tickets");
        singleEndpointTemplate = ticketsEndpoint.path("/{id}");
    }

    public TicketDto create(TicketDto e) {
        return ticketsEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .post(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE), TicketDto.class);
    }

    public Collection<TicketDto> readAll() {
        var res = ticketsEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .get(TicketDto[].class);
        return Arrays.asList(res);
    }

    public void setCurrentTicket(long id) {
        singleTicketEndpoint = singleEndpointTemplate.resolveTemplate("id", id);
    }

    public Optional<TicketDto> readOne() {
        var response = singleTicketEndpoint.request(MediaType.APPLICATION_JSON_TYPE).get();
        if (response.getStatus() == 200)
            return Optional.of(response.readEntity(TicketDto.class));
        else if (response.getStatus() == 404) {
            return Optional.empty();
        } else
            throw new RuntimeException(response.getStatusInfo().getReasonPhrase());
    }

    public void updateOne(TicketDto e) {
        singleTicketEndpoint.request(MediaType.APPLICATION_JSON_TYPE).put(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE));
    }

    public void deleteOne() {
        singleTicketEndpoint.request(MediaType.APPLICATION_JSON_TYPE).delete();
    }
}
