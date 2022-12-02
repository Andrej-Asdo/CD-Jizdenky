package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.api.model.TrainDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.TrainToDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.TrainToEntity;
import cz.cvut.fit.tjv.CDJizdenky.business.AbstractCrudService;
import cz.cvut.fit.tjv.CDJizdenky.business.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Train;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Function;

@RestController
@RequestMapping("/trains")
public class TrainController extends AbstractCrudController<Train, TrainDto, Long> {

    public TrainController(TrainService service, TrainToDto toDtoConverter, TrainToEntity toEntityConverter) {
        super(service, toDtoConverter, toEntityConverter);
    }
}
