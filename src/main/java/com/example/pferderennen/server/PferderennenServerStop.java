package com.example.pferderennen.server;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class PferderennenServerStop {
    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        URL url = new URL("http://localhost:" + port + "/stop");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        try {
            if (connection.getResponseCode() != 200) {
                throw new IOException("Server konnte nicht gestoppt werden.");
            }
            System.out.println("Pferderennen-Server auf Port " + port + " gestoppt.");
        } finally {
            connection.disconnect();
        }
    }
}
