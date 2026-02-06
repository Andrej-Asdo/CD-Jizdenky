package cz.cvut.fit.tjv.CDJizdenky.client.service;

import cz.cvut.fit.tjv.CDJizdenky.client.api_client.CustomerClient;
import cz.cvut.fit.tjv.CDJizdenky.client.api_client.TrainClient;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TicketDto;
import cz.cvut.fit.tjv.CDJizdenky.client.domain.TrainDto;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class TrainService {
    private TrainClient trainClient;
    private boolean currentTrainSet;

    public TrainService(TrainClient trainClient) {
        this.trainClient = trainClient;
    }

    public TrainDto create(TrainDto e) {
        return trainClient.create(e);
    }

    public Collection<TrainDto> readAll() {
        return trainClient.readAll();
    }

    public void setCurrentTrain(long id) {
        currentTrainSet = true;
        trainClient.setCurrentTrain(id);
    }

    public boolean isCurrentTrainSet() {
        return currentTrainSet;
    }

    public Optional<TrainDto> readOne() {
        return trainClient.readOne();
    }

    public void update(TrainDto e) {
        trainClient.updateOne(e);
    }

    public void update(Long trainNumber, String type, String initialStation, String finalStation) {
        var cur = trainClient.readOne();
        if (cur.isPresent()) {
            var train = cur.get();
            train.setTrainNumber(trainNumber);
            train.setType(type);
            train.setInitialStation(initialStation);
            train.setFinalStation(finalStation);
            update(train);
        }
    }

    public void deleteOne() {
        trainClient.deleteOne();
        currentTrainSet = false;
    }

    public Collection<TicketDto> readAllTrainTickets(Long Id) {
        return trainClient.readAllTrainTickets(Id);
    }
}
