package com.example.pferderennen.server;

import com.example.pferderennen.model.Anzeige;
import com.example.pferderennen.model.Pferd;
import com.example.pferderennen.model.PferderennenModel;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class PferderennenServer implements Anzeige {
    private HttpServer server;
    private PferderennenModel rennen;
    private int wartezeit;
    private OutputStream output;

    public PferderennenServer(int port) throws IOException {
        this(port, 100);
    }

    public PferderennenServer(int port, int wartezeit) throws IOException {
        this.wartezeit = wartezeit;
        server = HttpServer.create(new InetSocketAddress("localhost", port), 0);
        server.createContext("/pferde", this::pferde);
        server.createContext("/start", this::startRennen);
        server.createContext("/stop", this::stopServer);
        // Ohne eigenen Executor verarbeitet der Server die Anfragen nacheinander.
        // Deshalb läuft immer nur ein Rennen und output gehört zu dieser Anfrage.
    }

    public void start() {
        server.start();
    }

    public void stop() {
        server.stop(0);
    }

    public int getPort() {
        return server.getAddress().getPort();
    }

    private void pferde(HttpExchange exchange) throws IOException {
        System.out.println("Request: " + exchange.getRequestMethod() + " " + exchange.getRequestURI());
        rennen = new PferderennenModel(this, wartezeit);
        StringBuilder text = new StringBuilder();
        Pferd[] pferde = rennen.getPferde();
        for (int i = 0; i < pferde.length; i++) {
            // nummer;name;quote (Nummern beginnen bei 0)
            text.append(i + ";" + pferde[i].getName() + ";" + pferde[i].getQuote() + "\n");
        }
        byte[] daten = text.toString().getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        exchange.sendResponseHeaders(200, daten.length);
        try (OutputStream body = exchange.getResponseBody()) {
            body.write(daten);
            System.out.print(text);
        } finally {
            exchange.close();
        }
    }

    private void startRennen(HttpExchange exchange) throws IOException {
        System.out.println("Request: " + exchange.getRequestMethod() + " " + exchange.getRequestURI());
        if (rennen == null) {
            exchange.sendResponseHeaders(409, -1);
            exchange.close();
            return;
        }
        exchange.getResponseHeaders().set("Content-Type", "text/event-stream; charset=UTF-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-cache");
        // Länge 0 bedeutet hier: Die Antwort wird in fortlaufenden Stücken übertragen.
        exchange.sendResponseHeaders(200, 0);
        try (OutputStream body = exchange.getResponseBody()) {
            output = body;
            rennen.run();
        } catch (UncheckedIOException e) {
            // Der Client hat die Verbindung geschlossen. Das Rennen endet hier.
        } finally {
            output = null;
            rennen = null;
            exchange.close();
        }
    }

    private void stopServer(HttpExchange exchange) throws IOException {
        System.out.println("Request: " + exchange.getRequestMethod() + " " + exchange.getRequestURI());
        exchange.sendResponseHeaders(200, -1);
        exchange.close();
        // Erst die Antwort abschließen, dann den HTTP-Server außerhalb des Handlers stoppen.
        new Thread(this::stop).start();
    }

    private void sendeEvent(String text) {
        try {
            // Eine Leerzeile beendet ein SSE-Ereignis. flush sendet es sofort.
            String event = "data: " + text + "\n\n";
            output.write(event.getBytes(StandardCharsets.UTF_8));
            output.flush();
            System.out.print(event);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void rennenAnzeigen(Pferd[] pferde) {
        String text = "UPDATE";
        for (Pferd pferd : pferde) {
            text += ";" + pferd.getMeter();
        }
        sendeEvent(text);
    }

    @Override
    public void gewinnerAnzeigen(Pferd gewinner) {
        Pferd[] pferde = rennen.getPferde();
        for (int i = 0; i < pferde.length; i++) {
            if (pferde[i] == gewinner) {
                sendeEvent("WINNER;" + i);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        int wartezeit = args.length > 1 ? Integer.parseInt(args[1]) : 100;
        PferderennenServer server = new PferderennenServer(port, wartezeit);
        server.start();
        System.out.println("Pferderennen-Server: http://localhost:" + port);
    }
}
