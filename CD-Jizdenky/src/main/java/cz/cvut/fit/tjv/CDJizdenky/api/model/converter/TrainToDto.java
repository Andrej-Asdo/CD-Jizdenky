package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TrainDto;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class TrainToDto implements Function<Train, TrainDto> {

    @Override
    public TrainDto apply(Train train) {
        TrainDto ret = new TrainDto();
        ret.setTrainNumber(train.getID());
        ret.setType(train.getType());
        ret.setInitialStation(train.getInitialStation());
        ret.setFinalStation(train.getFinalStation());
        return ret;
    }
}
