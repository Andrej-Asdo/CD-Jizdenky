package cz.cvut.fit.tjv.CDJizdenky.business;

import cz.cvut.fit.tjv.CDJizdenky.dao.TrainRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.stereotype.Service;

/**
 * Business logic operations related to a train.
 */
@Service
public class TrainService extends AbstractCrudService<Train, Long> {
    public TrainService(TrainRepository trainRepository){
        super(trainRepository);
    }
}
