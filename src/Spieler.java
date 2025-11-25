import java.net.*;
import java.io.*;
public class Spieler {

	private String name;
	private String passwort;
	private Socket socket;
	private int anzahlSiege;
	
	public Spieler(String name,String passwort) {
		this.name = name;
		this.passwort = passwort;
	}
	
	public void erhoeheAnzahlSiege() {
		anzahlSiege ++;
	}
	
	public boolean pruefePasswort(String passwort) {
		if (this.passwort.equals(passwort)) {return true;}
		return false;
	}
	
	public void setSocket(Socket socket) {
		this.socket = socket;
	}
	
	public int getanzahlSiege() {
		return anzahlSiege;
	}
	
	public String getName() {return name;}
	
	public Socket getSocket() {return socket;}
}
