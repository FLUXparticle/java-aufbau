package com.example.northwind;

import javax.swing.event.ListSelectionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

public class ProdukteController {
    private NorthwindView view;
    private Database model;

    public ProdukteController() throws SQLException {
        model = new Database();
        view = new NorthwindView();
        view.setTitle("Northwind – Produkte");
        view.labelLinks.setText("Kategorien");
        view.labelRechts.setText("Produkte");
        try {
            view.listeLinks.setListData(model.getCategories().toArray(new Eintrag[0]));
        } catch (SQLException e) {
            model.close();
            view.dispose();
            throw e;
        }
        view.listeLinks.addListSelectionListener(this::ersteAuswahl);
        view.listeRechts.addListSelectionListener(this::zweiteAuswahl);
        view.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                try {
                    model.close();
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                }
            }
        });
    }

    private void ersteAuswahl(ListSelectionEvent event) {
        if (event.getValueIsAdjusting()) {
            return;
        }
        view.listeRechts.setListData(new Eintrag[0]);
        view.tfErgebnis.setText("");
        Eintrag auswahl = view.listeLinks.getSelectedValue();
        if (auswahl == null) {
            return;
        }
        try {
            view.listeRechts.setListData(model.getProducts(auswahl.getId()).toArray(new Eintrag[0]));
        } catch (SQLException e) {
            view.tfErgebnis.setText(e.getMessage());
        }
    }

    private void zweiteAuswahl(ListSelectionEvent event) {
        if (event.getValueIsAdjusting()) {
            return;
        }
        Eintrag auswahl = view.listeRechts.getSelectedValue();
        if (auswahl == null) {
            return;
        }
        try {
            view.tfErgebnis.setText("Bestellte Menge für " + auswahl.getName() + ": " + model.getOrderedQuantity(auswahl.getId()));
        } catch (SQLException e) {
            view.tfErgebnis.setText(e.getMessage());
        }
    }

    public static void main(String[] args) throws SQLException {
        ProdukteController controller = new ProdukteController();
        controller.view.setVisible(true);
    }
}
