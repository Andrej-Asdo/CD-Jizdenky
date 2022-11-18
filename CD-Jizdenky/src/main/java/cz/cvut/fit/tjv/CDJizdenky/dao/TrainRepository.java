package cz.cvut.fit.tjv.CDJizdenky.dao;

import cz.cvut.fit.tjv.CDJizdenky.domain.Train;

import java.util.Collection;

public interface TrainRepository extends CrudRepository<Train, Long> {
    Collection<Train> findAllByInitialStation(String station);

    Collection<Train> findAllByFinalStation(String station);
}
