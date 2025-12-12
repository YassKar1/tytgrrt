package com.example.eventDkc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.eventDkc.entities.Evenement;

public interface EvenementRepository extends JpaRepository<Evenement, Long>{

}
