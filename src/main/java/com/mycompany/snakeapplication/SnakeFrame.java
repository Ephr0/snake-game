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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;

/**
 * Main application window. Creates the menu bar and contains the GamePanel.
 */
public class SnakeFrame extends JFrame {

    private final GamePanel gamePanel;
    private final HighScoreDAO highScoreDAO;

    public SnakeFrame() {
        super("Rattlesnake in the Desert");

        this.highScoreDAO = new HighScoreDAO();

        JPanel container = new JPanel(new BorderLayout());
        this.gamePanel = new GamePanel(highScoreDAO);

        container.add(gamePanel, BorderLayout.CENTER);
        container.add(gamePanel.getBottomPanel(), BorderLayout.SOUTH);

        setContentPane(container);

        createMenuBar();
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }


    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu gameMenu = new JMenu("Game");

        JMenuItem restartItem = new JMenuItem("Restart");
        restartItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.restartGame();
            }
        });

        JMenuItem highScoreItem = new JMenuItem("High scores");
        highScoreItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HighScoreDialog dialog = new HighScoreDialog(SnakeFrame.this, highScoreDAO);
                dialog.setVisible(true);
            }
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(restartItem);
        gameMenu.add(highScoreItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        menuBar.add(gameMenu);
        setJMenuBar(menuBar);
    }
}

