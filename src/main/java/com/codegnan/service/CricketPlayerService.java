package com.codegnan.service;

import java.util.List;

import com.codegnan.model.CricketPlayer;

public interface CricketPlayerService {

    CricketPlayer addPlayer(CricketPlayer player);

    CricketPlayer findByPlayerId(Integer playerId);

    void deletePlayer(Integer playerId);

    CricketPlayer updatePlayer(Integer playerId, CricketPlayer player);

    List<CricketPlayer> findAllPlayers();
}
