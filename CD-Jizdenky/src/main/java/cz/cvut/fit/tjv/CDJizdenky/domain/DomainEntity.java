package cz.cvut.fit.tjv.CDJizdenky.domain;

import java.io.Serializable;



public interface DomainEntity<ID> extends Serializable {
    ID getID();
}
