package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.model.CricketPlayer;
import com.codegnan.repository.CricketPlayerRepository;

@Service
public class CricketPlayerServiceImpl 
        implements CricketPlayerService {

    private CricketPlayerRepository playerRepository;

    public CricketPlayerServiceImpl(CricketPlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public CricketPlayer addPlayer(CricketPlayer player) {
        return playerRepository.save(player);
    }

    @Override
    public CricketPlayer findByPlayerId(Integer playerId) {
        Optional<CricketPlayer> optional =
                playerRepository.findById(playerId);

        if (optional.isPresent()) {
            return optional.get();
        } else {
            throw new RuntimeException("Player Not Found");
        }
    }

    @Override
    public void deletePlayer(Integer playerId) {
        CricketPlayer dbPlayer = findByPlayerId(playerId);
        playerRepository.deleteById(dbPlayer.getPlayerId());
    }

    @Override
    public CricketPlayer updatePlayer(Integer playerId, CricketPlayer player) {

        CricketPlayer dbPlayer = findByPlayerId(playerId);

        dbPlayer.setName(player.getName());
        dbPlayer.setTeam(player.getTeam());
        dbPlayer.setRole(player.getRole());
        dbPlayer.setMatches(player.getMatches());
        dbPlayer.setRuns(player.getRuns());
        dbPlayer.setWickets(player.getWickets());

        return playerRepository.save(dbPlayer);
    }

    @Override
    public List<CricketPlayer> findAllPlayers() {
        return playerRepository.findAll();
    }
}
