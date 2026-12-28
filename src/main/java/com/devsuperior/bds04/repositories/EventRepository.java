package com.devsuperior.bds04.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsuperior.bds04.entities.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

	@Query(value = "SELECT obj FROM Event obj JOIN FETCH obj.city",
			countQuery = "SELECT COUNT(obj) FROM Event obj JOIN obj.city")
	Page<Event> searchAll(Pageable pageable);

}
