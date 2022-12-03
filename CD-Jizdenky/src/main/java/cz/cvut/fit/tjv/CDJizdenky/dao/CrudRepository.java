package cz.cvut.fit.tjv.CDJizdenky.dao;

import java.util.Collection;
import java.util.Optional;

public interface CrudRepository<T, ID> {
    /**
     * Save a given entity. Return it for other operations.
     *
     * @param entity must not be null.
     * @return the saved entity
     * @throws  IllegalArgumentException in case the given entity is null.
     */
    T save(T entity);

    /**
     * Retrieves the entity by its ID.
     *
     * @param id must not be null.
     * @return the entity with given id or empty if none found.
     * @throws IllegalArgumentException if id is null.
     */
    Optional<T> findById(ID id);

    /**
     * Checks if an entity with given ID exists.
     *
     * @param id must not be null
     * @return true if the entity with given ID exists, false otherwise.
     * @throws IllegalArgumentException if id is null
     */
    boolean existsById(ID id);

    /**
     * Returns all instances of the type
     *
     * @return all entities
     */
    Collection<T> findAll();

    /**
     * Deletes the entity with given ID.
     *
     * @param id must not be null.
     * @throws IllegalArgumentException if id is null.
     */
    void deleteById(ID id);

}
