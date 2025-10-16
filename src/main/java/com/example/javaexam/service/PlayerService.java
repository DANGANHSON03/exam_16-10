package com.example.javaexam.service;

import com.example.javaexam.entity.Indexer;
import com.example.javaexam.entity.Player;
import com.example.javaexam.repository.IndexerRepository;
import com.example.javaexam.repository.PlayerRepository;
import java.util.List;

public class PlayerService {
    private final PlayerRepository repo = new PlayerRepository();
    private final IndexerRepository indexerRepo = new IndexerRepository();


    public List<Player> getAllPlayers() {
        return repo.findAll();
    }

    public Player getPlayerById(int id) {
        return repo.findById(id);
    }

    public boolean savePlayer(Player p) {
        if (p.getPlayerId() == 0)
            return repo.insert(p);
        else
            return repo.update(p);
    }
    public boolean addPlayer(Player player) {
        return repo.insert(player);
    }
    public boolean updatePlayer(Player player) {
        return repo.update(player);
    }

    public boolean deletePlayer(int id) {
        return repo.delete(id);
    }

    public List<Indexer> getAllIndexers() {
        return indexerRepo.findAll();
    }

    public Indexer getIndexerById(int indexId) {
        return indexerRepo.findById(indexId);
    }

    public String validate(Player p) {
        if (p.getName() == null || p.getName().trim().isEmpty()) {
            return "Tên không được để trống.";
        }

        if (p.getFullName() == null || p.getFullName().trim().isEmpty()) {
            return "Họ tên đầy đủ không được để trống.";
        }
        if (p.getAge() == null || p.getAge().trim().isEmpty()) {
            return "Tuổi không được để trống.";
        }

        return null;
    }
}
