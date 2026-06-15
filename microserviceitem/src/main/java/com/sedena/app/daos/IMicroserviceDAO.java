package com.sedena.app.daos;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.sedena.app.entities.Item;
import java.util.List;



public interface IMicroserviceDAO extends CrudRepository<Item, Long>{
	@Query("SELECT i FROM Item i WHERE i.name=:name")
	Optional<Item> searchByName(@Param("name") String name);
}