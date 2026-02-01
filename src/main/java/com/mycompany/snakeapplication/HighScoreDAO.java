/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snakeapplication;

/**
 *
 * @author work-study
 */

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class HighScoreDAO {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/snakegame?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";  
    private static final String DB_PASS = "billy0720";    

    public void saveHighScore(String name, int score, long elapsedSeconds) {
        String sql = "INSERT INTO highscores (name, score, elapsed_seconds) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, score);
            ps.setLong(3, elapsedSeconds);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<HighScoreEntry> getTopHighScores(int limit) {
        List<HighScoreEntry> result = new ArrayList<>();

        String sql =
                "SELECT name, score, elapsed_seconds " +
                "FROM highscores " +
                "ORDER BY score DESC, elapsed_seconds ASC " +
                "LIMIT ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("name");
                    int score = rs.getInt("score");
                    long elapsed = rs.getLong("elapsed_seconds");

                    result.add(new HighScoreEntry(name, score, elapsed));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}

