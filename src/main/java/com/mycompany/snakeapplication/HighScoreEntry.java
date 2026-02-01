/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snakeapplication;

/**
 *
 * @author work-study
 */
public class HighScoreEntry {

    private final String name;
    private final int score;     
    private final long elapsedSeconds;

    public HighScoreEntry(String name, int score, long elapsedSeconds) {
        this.name = name;
        this.score = score;
        this.elapsedSeconds = elapsedSeconds;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public long getElapsedSeconds() {
        return elapsedSeconds;
    }
}

