package com.example.northwind;

import javax.swing.event.ListSelectionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

public class LieferantenController {
    private NorthwindView view;
    private Database model;

    public LieferantenController() throws SQLException {
        model = new Database();
        view = new NorthwindView();
        view.setTitle("Northwind – Lieferanten");
        view.labelLinks.setText("Länder");
        view.labelRechts.setText("Lieferanten");
        try {
            view.listeLinks.setListData(model.getSupplierCountries().toArray(new Eintrag[0]));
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
            view.listeRechts.setListData(model.getSuppliers(auswahl.getId()).toArray(new Eintrag[0]));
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
            view.tfErgebnis.setText("Produkte von " + auswahl.getName() + ": " + model.getProductCount(auswahl.getId()));
        } catch (SQLException e) {
            view.tfErgebnis.setText(e.getMessage());
        }
    }

    public static void main(String[] args) throws SQLException {
        LieferantenController controller = new LieferantenController();
        controller.view.setVisible(true);
    }
}
