package com.sidlogics.connection_service.repository;

import com.sidlogics.connection_service.entity.Person;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends Neo4jRepository<Person, Long> {

    Optional<Person> getByName(String name);

    Optional<Person> findByUserId(Long userId);

    @Query("MATCH (p:Person {userId: $userId})-[:CONNECTED_TO]-(connected:Person) RETURN connected")
    List<Person> getFirstDegreeConnections(Long userId);

}
