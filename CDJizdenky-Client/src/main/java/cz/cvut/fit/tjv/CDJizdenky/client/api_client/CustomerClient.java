package cz.cvut.fit.tjv.CDJizdenky.client.api_client;

import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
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
public class CustomerClient {
    private WebTarget customersEndpoint;
    private WebTarget singleEndpointTemplate;
    private WebTarget singleCustomerEndpoint;

    public CustomerClient(@Value("${server.url}") String apiUrl) {
        var c = ClientBuilder.newClient().register(LoggingFeature.builder().level(Level.ALL).build());
        customersEndpoint = c.target(apiUrl + "/customers");
        singleEndpointTemplate = customersEndpoint.path("/{id}");
    }

    public CustomerDto create(CustomerDto e) {
        return customersEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .post(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE), CustomerDto.class);
    }

    public Collection<CustomerDto> readAll() {
        var res = customersEndpoint.request(MediaType.APPLICATION_JSON_TYPE)
                .get(CustomerDto[].class);
        return Arrays.asList(res);
    }

    public void setCurrentCustomer(long id) {
        singleCustomerEndpoint = singleEndpointTemplate.resolveTemplate("id", id);
    }

    public Optional<CustomerDto> readOne() {
        var response = singleCustomerEndpoint.request(MediaType.APPLICATION_JSON_TYPE).get();
        if (response.getStatus() == 200)
            return Optional.of(response.readEntity(CustomerDto.class));
        else if (response.getStatus() == 404) {
            return Optional.empty();
        } else
            throw new RuntimeException(response.getStatusInfo().getReasonPhrase());
    }

    public void updateOne(CustomerDto e) {
        singleCustomerEndpoint.request(MediaType.APPLICATION_JSON_TYPE).put(Entity.entity(e, MediaType.APPLICATION_JSON_TYPE));
    }

    public void deleteOne() {
        singleCustomerEndpoint.request(MediaType.APPLICATION_JSON_TYPE).delete();
    }

}
