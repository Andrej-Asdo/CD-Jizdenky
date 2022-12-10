package cz.cvut.fit.tjv.CDJizdenky.client.api_client;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TrainDto;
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
public class TrainClient {
    private WebTarget trainsEndpoint;
    private WebTarget trainTicketsEndpoint;
    private WebTarget singleEndpointTemplate;
    private WebTarget singleTrainEndpoint;

    public TrainClient(@Value("${server.url}") String apiUrl) {
        var c = ClientBuilder.newClient().register(LoggingFeature.builder().level(Level.ALL).build());
        trainsEndpoint = c.target(apiUrl + "/trains");
        singleEndpointTemplate = trainsEndpoint.path("/{id}");
        trainTicketsEndpoint = c.target(apiUrl + "/tickets/train/{id}");
    }

    public TrainDto create(TrainDto e) {
        return trainsEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .post(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE), TrainDto.class);
    }

    public Collection<TrainDto> readAll() {
        var res = trainsEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .get(TrainDto[].class);
        return Arrays.asList(res);
    }

    public Collection<TicketDto> readAllTrainTickets(long id) {
        WebTarget singleTrainTicket = trainTicketsEndpoint.resolveTemplate("id", id);
        var res = singleTrainTicket.request(MediaType.APPLICATION_JSON_TYPE)
                .get(TicketDto[].class);
        return Arrays.asList(res);
    }

    public void setCurrentTrain(long id) {
        singleTrainEndpoint = singleEndpointTemplate.resolveTemplate("id", id);
    }

    public Optional<TrainDto> readOne() {
        var response = singleTrainEndpoint.request(MediaType.APPLICATION_JSON_TYPE).get();
        if (response.getStatus() == 200)
            return Optional.of(response.readEntity(TrainDto.class));
        else if (response.getStatus() == 404) {
            return Optional.empty();
        } else
            throw new RuntimeException(response.getStatusInfo().getReasonPhrase());
    }

    public void updateOne(TrainDto e) {
        singleTrainEndpoint.request(MediaType.APPLICATION_JSON_TYPE).put(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE));
    }

    public void deleteOne() {
        singleTrainEndpoint.request(MediaType.APPLICATION_JSON_TYPE).delete();
    }
}
