package com.example.northwind;

import javax.swing.event.ListSelectionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;

public class KundenController {
    private NorthwindView view;
    private Database model;

    public KundenController() throws SQLException {
        model = new Database();
        view = new NorthwindView();
        view.setTitle("Northwind – Kunden");
        view.labelLinks.setText("Angestellte");
        view.labelRechts.setText("Kunden");
        try {
            view.listeLinks.setListData(model.getEmployees().toArray(new Eintrag[0]));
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
            view.listeRechts.setListData(model.getCustomers(auswahl.getId()).toArray(new Eintrag[0]));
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
            view.tfErgebnis.setText("Bestellungen von " + auswahl.getName() + " bei " + view.listeLinks.getSelectedValue().getName() + ": " + model.getOrderCount(view.listeLinks.getSelectedValue().getId(), auswahl.getId()));
        } catch (SQLException e) {
            view.tfErgebnis.setText(e.getMessage());
        }
    }

    public static void main(String[] args) throws SQLException {
        KundenController controller = new KundenController();
        controller.view.setVisible(true);
    }
}
