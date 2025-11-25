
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
        Client client = new Client("localhost", 10007);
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
        }
    }
    public void registrieren(String benutzername, String passwort) {
        if(!verbunden) {
            print("Nicht verbunden zum Server. Nutze /verbinden um dich zu verbinden.");
            return;
        }
        out.println("REGISTER " + benutzername + " " + passwort);
    }
    public void anmelden(String benutzername, String passwort) {
        if(!verbunden) {
            print("Nicht verbunden zum Server. Nutze /verbinden um dich zu verbinden.");
            return;
        }
        out.println("LOGIN " + benutzername + " " + passwort);
    }
    public void neuesSpielStarten(){
        out.println("NEWGAME");
    }
    public void antworten(int a){
        out.println("ANTWORT " + a);
    }
    public void abmelden(){
        out.println("ABMELDEN");
    }
    private void listenForMessages() {
        try {
            String message;
            while (verbunden && (message = in.readLine()) != null) {
                message = inBefehl(message);
                print("\b\b< " + message);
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
                    trennen();
                    System.exit(1);
                } else if (input.charAt(0) == '/') {
                    befehlAusführen(input.substring(1));
                } else {
                    if(verbunden) out.println(input);
                    System.out.print("> ");
                }
            } catch (Exception e) {
                printErr("Fehler bei der Verarbeitung der Benutzereingabe: " + e.getMessage());
            }
        }
    }
    private String inBefehl(String befehl) {
        String[] args = befehl.split(" ");

        switch (args[0].toLowerCase()) {
            case "FRAGE" -> {
                befehl = befehl.substring(6); 
                print("Waehle deine Antwort (0-3) und druecke Enter:");
            }
        }
        return befehl;
    }
    private void befehlAusführen(String befehl) {
        String[] args = befehl.split(" ");

        switch (args[0].toLowerCase()) {
            case "trennen", "exit", "disconnect"    -> trennen();
            case "verbinden", "connect"             -> verbinden();
            case "anmelden", "login"                -> anmelden(args[1], args[2]);
            case "register", "registrieren"         -> registrieren(args[1], args[2]);
            case "newgame", "start"                 -> neuesSpielStarten();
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
    private void printErr(String msg) {
        System.err.println(msg);
        System.out.print("> ");
    }
}
