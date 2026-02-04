package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.CricketPlayer;
import com.codegnan.service.CricketPlayerService;

@RestController
@RequestMapping("/api/players")
public class CricketPlayerController {

    private static final Logger log =
            LoggerFactory.getLogger(CricketPlayerController.class);

    private CricketPlayerService playerService;

    public CricketPlayerController(CricketPlayerService playerService) {
        this.playerService = playerService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CricketPlayer createPlayer(@RequestBody CricketPlayer player) {
        log.info("Creating Player {}", player.getName());
        return playerService.addPlayer(player);
    }

    // GET BY ID
    @GetMapping("/{playerId}")
    public CricketPlayer getPlayer(@PathVariable Integer playerId) {
        return playerService.findByPlayerId(playerId);
    }

    // GET ALL
    @GetMapping
    public List<CricketPlayer> getAllPlayers() {
        return playerService.findAllPlayers();
    }

    // UPDATE
    @PutMapping("/{playerId}")
    public CricketPlayer updatePlayer(
            @PathVariable Integer playerId,
            @RequestBody CricketPlayer player) {
        return playerService.updatePlayer(playerId, player);
    }

    // DELETE
    @DeleteMapping("/{playerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Integer playerId) {
        playerService.deletePlayer(playerId);
    }
}
