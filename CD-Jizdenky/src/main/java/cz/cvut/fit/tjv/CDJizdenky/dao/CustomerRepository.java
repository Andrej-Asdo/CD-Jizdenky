package cz.cvut.fit.tjv.CDJizdenky.dao;

import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;

import java.util.Collection;

public interface CustomerRepository extends CrudRepository<Customer, Long> {
}
