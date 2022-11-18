package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.dao.TrainRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface TrainJpaRepository extends TrainRepository, JpaRepository<Train, Long> {
    @Override
    Collection<Train> findAllByInitialStation(String station);

    @Override
    Collection<Train> findAllByFinalStation(String station);
}
