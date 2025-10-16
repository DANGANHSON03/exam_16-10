package com.example.javaexam.repository;

import com.example.javaexam.entity.Indexer;
import com.example.javaexam.helper.MySqlHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IndexerRepository {

    public List<Indexer> findAll() {
        List<Indexer> list = new ArrayList<>();
        String sql = "SELECT * FROM indexer ORDER BY index_id";

        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Indexer i = new Indexer();
                i.setIndexId(rs.getInt("index_id"));
                i.setName(rs.getString("name"));
                i.setValueMin(rs.getFloat("valueMin"));
                i.setValueMax(rs.getFloat("valueMax"));
                list.add(i);
            }

        } catch (SQLException e) {
            System.err.println("Error when fetching indexers: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public Indexer findById(int id) {
        String sql = "SELECT * FROM indexer WHERE index_id = ?";
        Indexer i = null;

        try (Connection conn = MySqlHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    i = new Indexer();
                    i.setIndexId(rs.getInt("index_id"));
                    i.setName(rs.getString("name"));
                    i.setValueMin(rs.getFloat("valueMin"));
                    i.setValueMax(rs.getFloat("valueMax"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error when fetching indexer by ID: " + e.getMessage());
            e.printStackTrace();
        }

        return i;
    }
}
