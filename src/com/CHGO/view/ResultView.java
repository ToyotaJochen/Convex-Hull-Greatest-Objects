package com.CHGO.view;

import com.CHGO.control.Controller;

import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.ArrayList;


public class ResultView extends JFrame {

    private Controller controller;
    private MainFrame mainFrame;

    private JTextArea results;

    private Path currentFile;

    JButton refresh;
    JButton close;
    JButton export;

    public ResultView(MainFrame mainFrame) {
        super("Result View");
        this.mainFrame = mainFrame;
        this.controller = mainFrame.getController();
        this.currentFile = controller.getOpenFileName();
        results = new JTextArea();
        add(results);
        results.setEditable(false);
        printPointsOnTextField(new ArrayList<Point>());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setMinimumSize(new Dimension(640,450));
		setLocationRelativeTo(mainFrame);
		setVisible(true);
    }

    private void printPointsOnTextField(ArrayList<Point> points) {
        if (this.currentFile == null) {
            results.setText("Keine Datenset ausgewählt. \n" +
                    "Bitte Speichern Sie die aktuelle Punktmenge.");
        } else {
            results.setText("—————————————————————————————————————————————————————\n" +
                    "Results for" + currentFile.toString() +"\n" +
                    "—————————————————————————————————————————————————————\n" +
                    "Points: " + String.valueOf(controller.getNrOfPoints()) + "\n" +
                    "\n" +
                    "Last Changed: <DATE>\n" +
                    "\n" +
                    "Specification of Triangle Algorithm: Dobkin/Snyder[1979]\n" +
                    "\n" +
                    "Elapsed Time (in MS): <TIME>\n" +
                    "—————————————————————————————————————————————————————\n" +
                    "\n" +
                    "DIAMETER" +
                    "\n" +
                    "—————————————————————————————————————————————————————\n" +
                    "\t\t\t\t\t\t\t|\n" +
                    "\tQUADRANGLE\t|\n" +
                    "\t\t\t\t\t\t\t|\n" +
                    "—————————————————————————————————————————————————————\n" +
                    "\t\t\t\t\t\t\t|\n" +
                    "\tTRIANGLE\t\t|\n" +
                    "\t\t\t\t\t\t\t|\n" +
                    "—————————————————————————————————————————————————————\n");
        }

    }



}
