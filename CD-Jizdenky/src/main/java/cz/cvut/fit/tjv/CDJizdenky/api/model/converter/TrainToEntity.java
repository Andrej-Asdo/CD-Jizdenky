package cz.cvut.fit.tjv.CDJizdenky.api.model.converter;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TrainDto;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class TrainToEntity implements Function<TrainDto, Train> {

    @Override
    public Train apply(TrainDto trainDto) {
        return new Train(trainDto.getTrainNumber(),trainDto.getType() ,trainDto.getInitialStation(), trainDto.getFinalStation());
    }
}
