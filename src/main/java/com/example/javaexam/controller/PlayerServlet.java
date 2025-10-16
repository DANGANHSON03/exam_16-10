package com.example.javaexam.controller;

import com.example.javaexam.entity.Indexer;
import com.example.javaexam.entity.Player;
import com.example.javaexam.service.PlayerService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.DataTruncation;
import java.util.ArrayList;
import java.util.List;

public class PlayerServlet extends HttpServlet {
    private PlayerService playerService;
    @Override
    public void init() throws ServletException {
        super.init();
        playerService = new PlayerService();
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if (action == null) {
                action = "insert";
            }

            switch (action) {
                case "insert":
                    insertPlayer(req, resp);
                    break;
                case "update":
                    updatePlayer(req, resp);
                    break;
                default:
                    listPlayers(req, resp);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Error: " + e.getMessage());
            listPlayers(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        if (action == null) action = "insert";

        switch (action) {
            case "update":
                updatePlayer(req, resp);
                break;
            case "insert":
            default:
                insertPlayer(req, resp);
                break;
        }
    }

    private void listPlayers(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Player> players = playerService.getAllPlayers();
        List<Indexer> indexers = playerService.getAllIndexers();

        req.setAttribute("players", players);
        req.setAttribute("indexers", indexers);
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int playerId = Integer.parseInt(req.getParameter("id"));
            Player player = playerService.getPlayerById(playerId);
            List<Indexer> indexers = playerService.getAllIndexers();

            req.setAttribute("player", player);
            req.setAttribute("indexers", indexers);
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/players?error=InvalidID");
        }
    }
    private void updatePlayer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String playerIdStr = req.getParameter("player_id");
        String name = req.getParameter("name");
        String fullName = req.getParameter("full_name");
        String age = req.getParameter("age");
        String indexIdStr = req.getParameter("index_id");

        String error = validateForm(name, fullName, age, indexIdStr);
        if (error != null) {
            req.setAttribute("error", error);
            listPlayers(req, resp);
            return;
        }

        try {
            Player player = new Player();
            player.setPlayerId(Integer.parseInt(playerIdStr));
            player.setName(name.trim());
            player.setFullName(fullName.trim());
            player.setAge(age.trim());
            player.setIndexId(Integer.parseInt(indexIdStr));

            boolean ok = playerService.updatePlayer(player);
            if (ok)
                resp.sendRedirect(req.getContextPath() + "/players?message=updated");
            else {
                req.setAttribute("error", "Failed to update player!");
                listPlayers(req, resp);
            }

        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid player ID!");
            listPlayers(req, resp);
        }
    }
    private String validateForm(String name, String fullName, String age, String indexIdStr) {
        StringBuilder sb = new StringBuilder();

        if (name == null || name.trim().isEmpty())
            sb.append("Name is required. ");
        if (fullName == null || fullName.trim().isEmpty())
            sb.append("Full name is required. ");
        if (age == null || age.trim().isEmpty()) {
            sb.append("Age is required. ");
        } else {
            try {
                int ageInt = Integer.parseInt(age);
                if (ageInt < 0 || ageInt > 100)
                    sb.append("Age must be between 0 and 100. ");
            } catch (NumberFormatException e) {
                sb.append("Age must be a valid number. ");
            }
        }
        if (indexIdStr == null || indexIdStr.trim().isEmpty())
            sb.append("Index is required. ");

        return sb.length() > 0 ? sb.toString() : null;
    }


    private void insertPlayer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String fullName = req.getParameter("full_name");
        String age = req.getParameter("age");
        String indexIdStr = req.getParameter("index_id");

        String error = validateForm(name, fullName, age, indexIdStr);
        if (error != null) {
            req.setAttribute("error", error);
            listPlayers(req, resp);
            return;
        }

        Player player = new Player();
        player.setName(name.trim());
        player.setFullName(fullName.trim());
        player.setAge(age.trim());
        player.setIndexId(Integer.parseInt(indexIdStr));

        boolean ok = playerService.addPlayer(player);
        if (ok)
            resp.sendRedirect(req.getContextPath() + "/players?message=added");
        else {
            req.setAttribute("error", "Failed to add player!");
            listPlayers(req, resp);
        }
    }
}
