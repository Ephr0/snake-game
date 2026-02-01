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
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class HighScoreDialog extends JDialog {

    public HighScoreDialog(Frame owner, HighScoreDAO dao) {
        super(owner, "High Scores", true);

        List<HighScoreEntry> scores = dao.getTopHighScores(10);

        String[] columnNames = { "Rank", "Name", "Food eaten", "Time (s)" };
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        int rank = 1;
        for (HighScoreEntry entry : scores) {
            model.addRow(new Object[]{
                    rank++,
                    entry.getName(),
                    entry.getScore(),
                    entry.getElapsedSeconds()
            });
        }

        JTable table = new JTable(model);
        table.setEnabled(false);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }
}

