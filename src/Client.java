
import java.net.Socket;

public class Client {
    Socket socket;
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
    public Client(String host, int port) {
        // Constructor implementation
    }
    public boolean verbinden() {
        return true;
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
}
