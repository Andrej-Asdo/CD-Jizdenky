package cz.cvut.fit.tjv.CDJizdenky.api;

import cz.cvut.fit.tjv.CDJizdenky.api.model.CustomerDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.CustomerToDto;
import cz.cvut.fit.tjv.CDJizdenky.api.model.converter.CustomerToEntity;
import cz.cvut.fit.tjv.CDJizdenky.business.AbstractCrudService;
import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Function;

@RestController
@RequestMapping("/customers")
public class CustomerController extends AbstractCrudController<Customer, CustomerDto, Long> {
    public CustomerController(CustomerService service, CustomerToDto toDtoConverter, CustomerToEntity toEntityConverter) {
        super(service, toDtoConverter, toEntityConverter);
    }
}
