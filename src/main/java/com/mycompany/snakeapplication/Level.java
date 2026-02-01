/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snakeapplication;

/**
 *
 * @author work-study
 */

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Level {

    private final int width; 
    private final int height;
    private final List<Point> rocks;
    private final Random random;

    public Level(int width, int height, long seed) {
        this.width = width;
        this.height = height;
        this.rocks = new ArrayList<>();
        this.random = new Random(seed);
        generateRocks();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Point> getRocks() {
        return rocks;
    }

    private void generateRocks() {
        int numCells = width * height;
        int rockCount = numCells / 16;

        int centerX = width / 2;
        int centerY = height / 2;

        while (rocks.size() < rockCount) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);

            if (Math.abs(x - centerX) <= 2 && Math.abs(y - centerY) <= 2) {
                continue;
            }

            Point p = new Point(x, y);
            if (!rocks.contains(p)) {
                rocks.add(p);
            }
        }
    }

    public Point generateFoodPosition(List<Point> snakeSegments) {
        while (true) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            Point candidate = new Point(x, y);

            if (rocks.contains(candidate)) {
                continue;
            }
            if (snakeSegments.contains(candidate)) {
                continue;
            }
            return candidate;
        }
    }

    public boolean isRockAt(Point p) {
        return rocks.contains(p);
    }

    public boolean isInsideBounds(Point p) {
        return p.x >= 0 && p.x < width && p.y >= 0 && p.y < height;
    }
}

