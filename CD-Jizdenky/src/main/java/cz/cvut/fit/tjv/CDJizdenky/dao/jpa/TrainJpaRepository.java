package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.dao.TrainRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface TrainJpaRepository extends JpaRepository<Train, Long> {

    Collection<Train> findAllByInitialStation(String station);


    Collection<Train> findAllByFinalStation(String station);
}
