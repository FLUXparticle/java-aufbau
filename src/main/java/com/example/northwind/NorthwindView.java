package com.example.northwind;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class NorthwindView extends JFrame {
    JLabel labelLinks;
    JLabel labelRechts;
    JList<Eintrag> listeLinks;
    JList<Eintrag> listeRechts;
    JTextField tfErgebnis;

    public NorthwindView() {
        setTitle("Northwind");
        setSize(700, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel listen = new JPanel(new GridLayout(1, 2, 10, 0));
        JPanel links = new JPanel(new BorderLayout());
        labelLinks = new JLabel();
        links.add(labelLinks, BorderLayout.NORTH);
        listeLinks = new JList<>();
        listeLinks.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        links.add(new JScrollPane(listeLinks), BorderLayout.CENTER);
        listen.add(links);

        JPanel rechts = new JPanel(new BorderLayout());
        labelRechts = new JLabel();
        rechts.add(labelRechts, BorderLayout.NORTH);
        listeRechts = new JList<>();
        listeRechts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        rechts.add(new JScrollPane(listeRechts), BorderLayout.CENTER);
        listen.add(rechts);
        add(listen, BorderLayout.CENTER);

        tfErgebnis = new JTextField();
        tfErgebnis.setEditable(false);
        add(tfErgebnis, BorderLayout.SOUTH);
    }
}
