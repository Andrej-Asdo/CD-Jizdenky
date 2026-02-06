package cz.cvut.fit.tjv.CDJizdenky.business;


import cz.cvut.fit.tjv.CDJizdenky.domain.DomainEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;

import java.util.Collection;
import java.util.Optional;

/**
 * Common superclass for business logic of all entities supporting operations Create, Read, Update, Delete.
 *
 * @param <K> Type of (primary) key.
 * @param <E> Type of entity
 */

public abstract class AbstractCrudService<E extends DomainEntity<K>, K> {
    protected final CrudRepository<E, K> repository;

    protected AbstractCrudService(CrudRepository<E, K> repository) {
        this.repository = repository;
    }


    /**
     * Attempts to store a new entity. Throws an exception if entity with the same key exists.
     * @param entity entity to be stored
     * @return the entity saved
     * @throws EntityStateException when entity with the same key already exists
     */
    public E create(E entity) throws EntityStateException{
        if(entity.getID() != null && repository.existsById(entity.getID()))
            throw new EntityStateException(entity);
        return repository.save(entity);
    }

    public Optional<E> readById(K id){
        return repository.findById(id);
    }

    public Collection<E> readAll(){
        return (Collection<E>) repository.findAll();
    }

    /**
     * Update the entity stored.
     * @param entity the entity updated
     * @return the entity updated
     * @throws EntityStateException if the entity cannot be found
     */
    public E update(E entity) throws EntityStateException{
        if(repository.existsById(entity.getID()))
            return repository.save(entity);
        else
            throw new EntityStateException();
    }

    public void deleteById(K id)
    {
        repository.deleteById(id);
    }
}
