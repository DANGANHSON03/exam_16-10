package com.example.javaexam.repository;

import com.example.javaexam.entity.Player;
import com.example.javaexam.helper.MySqlHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerRepository {

    public List<Player> findAll() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT p.*, i.name AS index_name " +
                "FROM player p JOIN indexer i ON p.index_id = i.index_id " +
                "ORDER BY p.player_id DESC";

        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Player p = new Player();
                p.setPlayerId(rs.getInt("player_id"));
                p.setName(rs.getString("name"));
                p.setFullName(rs.getString("full_name"));
                p.setAge(rs.getString("age"));
                p.setIndexId(rs.getInt("index_id"));
                p.setIndexName(rs.getString("index_name"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Player findById(int id) {
        String sql = "SELECT * FROM player WHERE player_id=?";
        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Player p = new Player();
                    p.setPlayerId(rs.getInt("player_id"));
                    p.setName(rs.getString("name"));
                    p.setFullName(rs.getString("full_name"));
                    p.setAge(rs.getString("age"));
                    p.setIndexId(rs.getInt("index_id"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Player p) {
        String sql = "INSERT INTO player(name, full_name, age, index_id) VALUES (?,?,?,?)";
        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getFullName());
            ps.setString(3, p.getAge());
            ps.setInt(4, p.getIndexId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Player p) {
        String sql = "UPDATE player SET name=?, full_name=?, age=?, index_id=? WHERE player_id=?";
        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getFullName());
            ps.setString(3, p.getAge());
            ps.setInt(4, p.getIndexId());
            ps.setInt(5, p.getPlayerId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM player WHERE player_id=?";
        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
