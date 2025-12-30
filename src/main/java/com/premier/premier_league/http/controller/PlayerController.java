package com.premier.premier_league.http.controller;

import com.premier.premier_league.domain.player.Player;
import com.premier.premier_league.domain.player.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/players")
public class PlayerController {
    private final PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public List<Player> getAll(){
        return playerService.getPlayers();
    }

    //dtos not created yet
    @GetMapping(path = "/team")
    public List<Player> getPlayersByTeam(
            String team,
            @RequestParam(required = false)
            String position){

        if(position == null){
            return playerService.getPlayersByTeam(team);
        } else {
            return playerService.getPlayersByTeamAndPosition(team, position);
        }

    }

    @GetMapping(path = "/name")
    public List<Player> getPlayersByName(String playerName){
        return playerService.getPlayersByName(playerName);
    }

    @GetMapping(path = "/position")
    public List<Player> getPlayersByPosition(String position){
        return playerService.getPlayersByPosition(position);
    }

    @GetMapping(path = "/nation")
    public List<Player> getPlayersByNation(String nation){
        return playerService.getPlayersByNation(nation);
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player){
        Player createdPlayer = playerService.addPlayer(player);
        return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player){
        Player updatedPlayer = playerService.updatePlayer(player);

        if(updatedPlayer != null){
            return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{playerName}")
    public ResponseEntity<String> deletePlayer(@PathVariable String playerName){
        playerService.deletePlayer(playerName);

        return new ResponseEntity<>("Player deleted successfully", HttpStatus.OK);
    }
}
