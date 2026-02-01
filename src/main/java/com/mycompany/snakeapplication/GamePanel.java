/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.snakeapplication;

/**
 *
 * @author work-study
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    public static final int CELL_SIZE = 20;
    public static final int GRID_WIDTH = 30;
    public static final int GRID_HEIGHT = 20;
    public static final int PANEL_WIDTH = GRID_WIDTH * CELL_SIZE;
    public static final int PANEL_HEIGHT = GRID_HEIGHT * CELL_SIZE;

    private static final int TICK_MILLIS = 150;

    private final Timer timer;
    private Level level;
    private List<Point> snake;
    private Direction direction;
    private Direction pendingDirection;
    private boolean growOnNextMove;
    private boolean waitingForFirstMove = true;

    private Point food;
    private int foodEaten;

    private long startTimeMillis;
    private long elapsedMillis;
    private JPanel bottomPanel;
    private JLabel timeLabel;
    private JLabel scoreLabel;


    private enum GameState { RUNNING, GAME_OVER }
    private GameState state;

    private final HighScoreDAO highScoreDAO;

    public GamePanel(HighScoreDAO highScoreDAO) {
        this.highScoreDAO = highScoreDAO;
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        bottomPanel = new JPanel(new BorderLayout());
        timeLabel = new JLabel("Time: 0 s");
        scoreLabel = new JLabel("Food: 0");
        timeLabel.setHorizontalAlignment(JLabel.LEFT);
        scoreLabel.setHorizontalAlignment(JLabel.RIGHT);

        bottomPanel.add(timeLabel, BorderLayout.WEST);
        bottomPanel.add(scoreLabel, BorderLayout.EAST);

        this.timer = new Timer(TICK_MILLIS, this);
        startNewLevel();
    }

    private void startNewLevel() {
        long seed = System.currentTimeMillis();
        this.level = new Level(GRID_WIDTH, GRID_HEIGHT, seed);

        this.snake = new ArrayList<>();
        int centerX = GRID_WIDTH / 2;
        int centerY = GRID_HEIGHT / 2;

        Direction[] dirs = Direction.values();
        this.direction = dirs[(int) (Math.random() * dirs.length)];
        this.pendingDirection = this.direction;

        Point head = new Point(centerX, centerY);
        Point tail = new Point(centerX, centerY);

        switch (direction) {
            case UP: tail.y = centerY + 1; break;
            case DOWN: tail.y = centerY - 1; break;
            case LEFT: tail.x = centerX + 1; break;
            case RIGHT: tail.x = centerX - 1; break;
        }

        snake.add(head);
        snake.add(tail);

        growOnNextMove = false;
        foodEaten = 0;

        waitingForFirstMove = true;

        food = level.generateFoodPosition(snake);

        state = GameState.RUNNING;
        elapsedMillis = 0;

        requestFocusInWindow();
    }
    
    public JPanel getBottomPanel() {
        return bottomPanel;
    }

    public void restartGame() {
        timer.stop();
        startNewLevel();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (state == GameState.RUNNING) {
            stepGame();
            repaint();
        }
    }

    private void stepGame() {
        elapsedMillis = System.currentTimeMillis() - startTimeMillis;
        timeLabel.setText("Time: " + (elapsedMillis / 1000) + " s");
        scoreLabel.setText("Food: " + foodEaten);

        if (pendingDirection != null && !isOpposite(direction, pendingDirection)) {
            direction = pendingDirection;
        }

        Point oldHead = snake.get(0);
        Point newHead = new Point(oldHead);

        switch (direction) {
            case UP: newHead.y -= 1; break;
            case DOWN: newHead.y += 1; break;
            case LEFT: newHead.x -= 1; break;
            case RIGHT: newHead.x += 1; break;
        }

        if (!level.isInsideBounds(newHead) ||
            level.isRockAt(newHead) ||
            snake.contains(newHead)) {
            gameOver();
            return;
        }

        snake.add(0, newHead);

        if (!growOnNextMove) {
            snake.remove(snake.size() - 1);
        } else {
            growOnNextMove = false;
        }

        if (newHead.equals(food)) {
            foodEaten++;
            growOnNextMove = true;
            food = level.generateFoodPosition(snake);
        }
    }

    private boolean isOpposite(Direction d1, Direction d2) {
        return (d1 == Direction.UP && d2 == Direction.DOWN)
                || (d1 == Direction.DOWN && d2 == Direction.UP)
                || (d1 == Direction.LEFT && d2 == Direction.RIGHT)
                || (d1 == Direction.RIGHT && d2 == Direction.LEFT);
    }

    private void gameOver() {
        state = GameState.GAME_OVER;
        timer.stop();

        long elapsedSeconds = elapsedMillis / 1000;
        String message = "Game over!\nFood eaten: " + foodEaten +
                "\nElapsed time: " + elapsedSeconds + " s\n\nEnter your name:";
        String name = JOptionPane.showInputDialog(this, message);

        if (name != null && !name.trim().isEmpty()) {
            highScoreDAO.saveHighScore(name.trim(), foodEaten, elapsedSeconds);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGrid(g);
        drawRocks(g);
        drawSnake(g);
        drawFood(g);
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        for (int x = 0; x <= GRID_WIDTH; x++)
            g.drawLine(x * CELL_SIZE, 0, x * CELL_SIZE, PANEL_HEIGHT);
        for (int y = 0; y <= GRID_HEIGHT; y++)
            g.drawLine(0, y * CELL_SIZE, PANEL_WIDTH, y * CELL_SIZE);
    }

    private void drawRocks(Graphics g) {
        g.setColor(new Color(139, 69, 19));
        for (Point rock : level.getRocks())
            fillCell(g, rock);
    }

    private void drawSnake(Graphics g) {
        for (int i = 0; i < snake.size(); i++) {
            g.setColor(i == 0 ? Color.GREEN : new Color(0, 100, 0));
            fillCell(g, snake.get(i));
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        fillCell(g, food);
    }


    private void fillCell(Graphics g, Point p) {
        int x = p.x * CELL_SIZE;
        int y = p.y * CELL_SIZE;
        g.fillRect(x + 1, y + 1, CELL_SIZE - 2, CELL_SIZE - 2);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (state != GameState.RUNNING) return;

        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) pendingDirection = Direction.UP;
        else if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) pendingDirection = Direction.DOWN;
        else if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) pendingDirection = Direction.LEFT;
        else if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) pendingDirection = Direction.RIGHT;

        if (waitingForFirstMove) {
            waitingForFirstMove = false;
            startTimeMillis = System.currentTimeMillis();
            timer.start();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
