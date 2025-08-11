package com.hexaware.cricket.service;

import java.util.List;
import com.hexaware.cricket.dto.PlayerDTO;
import com.hexaware.cricket.entity.Player;

public interface PlayerService {
    List<Player> getAllPlayers();
    Player getPlayerById(Long id);
    Player createPlayer(PlayerDTO playerDTO);
    Player updatePlayer(Long id, PlayerDTO playerDTO);
    void deletePlayer(Long id);
}
