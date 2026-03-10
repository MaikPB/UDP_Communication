package org.example;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public void avvia(String host, int porta) {

        try {

            socket = new Socket(host, porta);

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            System.out.println("Inserisci un messaggio:");
            String messaggio = scanner.nextLine();

            scrivi(messaggio);

            String risposta = leggi();
            System.out.println("Risposta dal server: " + risposta);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void scrivi(String messaggio) {
        out.println(messaggio);
    }

    public String leggi() throws IOException {
        return in.readLine();
    }
}