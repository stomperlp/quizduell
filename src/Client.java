
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    Socket socket;
    Boolean verbunden = false;
    private PrintWriter out;
    private BufferedReader in;
    private Scanner scanner;

    String host;
    int port;
    public static void main(String[] args) throws Exception {
        Client client = new Client("127.0.0.1", 0);
    }
    public Client(String host, int port) {
        this.host = host;
        this.port = port;
        System.out.println("Client erstellt: " + host + ":" + port);
        verbinden();
        nutzerEingabe();
        
    }
    public boolean verbinden() {
        try {
            socket = new Socket(host, port);
            out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
            verbunden = true;
            print("Verbunden mit Chat Server auf " + host + ":" + port);
            // Thread für eingehende Nachrichten
            Thread messageListener = new Thread(this::listenForMessages);
            messageListener.setDaemon(true);
            messageListener.start();
            // Thread für Benutzereingaben
            return true;
        } catch (IOException e) {
            return false;
        } finally {
            trennen();
        }
    }
    public void registrieren(String benutzername, String passwort) {
        // Registration implementation
    }
    public void anmelden(String benutzername, String passwort) {
        // Registration implementation
    }
    public void neuesSpielStarten(){
        // Start new game implementation
    }
    public void antworten(int a){
        // Answer implementation
    }
    public void abmelden(){
        // Logout implementation
    }
    private void listenForMessages() {
        try {
            String message;
            while (verbunden && (message = in.readLine()) != null) {
                print(message);
            }
        } catch (IOException e) {
            if (verbunden) {
                System.err.println("Verbindung zum Server verloren: " + e.getMessage());
            }
        }
    }
    private void nutzerEingabe() {
        scanner = new Scanner(System.in);
        String input;
        while (true) {
                try {
                input = scanner.nextLine();
                if (input.length() == 0) {
                    System.out.print("> ");
                } else if (input.equals(":q")) {
                    System.exit(1);
                } else if (input.charAt(0) == '/') {
                    befehlAusführen(input.substring(1));
                } else {
                    if(verbunden) out.println(input);
                    System.out.print("> ");
                }
            } catch (Exception e) {
                System.err.println("Fehler bei der Verarbeitung der Benutzereingabe: " + e.getMessage());
            }
        }
    }

    private void befehlAusführen(String befehl) {
        switch (befehl) {
            case "trennen", "exit", "disconnect"    -> trennen();
            case "verbinden", "connect"             -> verbinden();
            default -> print("Unbekannter Befehl: " + befehl);
        }
    }
    private void trennen() {
        verbunden = false;
        try {
            if (out != null) {
                out.close();
            }
            if (in != null) {
                in.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            print("/!\\ Verbindung getrennt. /verbinden um es erneut zu versuchen!");
        } 
        catch (IOException e) {
                System.err.println("Fehler beim Trennen: " + e.getMessage());
        }
    }
    private void print(String msg) {
        System.out.println(msg);
        System.out.print("> ");
    }
}
