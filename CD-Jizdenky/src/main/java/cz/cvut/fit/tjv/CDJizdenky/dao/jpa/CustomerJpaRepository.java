package cz.cvut.fit.tjv.CDJizdenky.dao.jpa;

import cz.cvut.fit.tjv.CDJizdenky.dao.CustomerRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerJpaRepository extends CustomerRepository, JpaRepository<Customer, Long> {
}
