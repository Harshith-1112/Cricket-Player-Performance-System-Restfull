package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.model.CricketPlayer;

@Repository
public interface CricketPlayerRepository 
        extends JpaRepository<CricketPlayer, Integer> {

}
