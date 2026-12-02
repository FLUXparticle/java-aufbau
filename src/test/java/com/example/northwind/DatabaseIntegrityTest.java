package com.example.northwind;

import org.junit.jupiter.api.Test;

import java.sql.DriverManager;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseIntegrityTest {
    @Test
    void datenbankIstIntakt() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:sqlite::resource:northwind.db");
             var statement = connection.createStatement();
             var result = statement.executeQuery("PRAGMA integrity_check")) {
            assertTrue(result.next());
            assertEquals("ok", result.getString(1));
            assertFalse(result.next());
        }
    }

    @Test
    void umlauteSindKorrektGespeichert() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:sqlite::resource:northwind.db");
             var statement = connection.createStatement();
             var result = statement.executeQuery("SELECT CompanyName FROM Customers WHERE CustomerID = 'KOENE'")) {
            assertTrue(result.next());
            assertEquals("Königlich Essen", result.getString(1));
        }
    }
}
