package org.example;

import java.io.*;
import java.net.*;

public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private int porta;

    public Server(int porta) {
        this.porta = porta;
    }

    public void avvia() {
        try {

            serverSocket = new ServerSocket(porta);
            System.out.println("Server in ascolto sulla porta " + porta);

            clientSocket = serverSocket.accept();
            System.out.println("Client connesso");

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            String messaggio = leggi();
            System.out.println("Messaggio ricevuto: " + messaggio);

            scrivi(messaggio);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String leggi() throws IOException {
        return in.readLine();
    }

    public void scrivi(String messaggio) {
        out.println(messaggio);
    }
}