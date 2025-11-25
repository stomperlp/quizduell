import java.net.*;
import java.util.ArrayList;


import java.io.*;
public class Spiel {

	Spieler spieler1;
	Spieler spieler2;
	private PrintWriter outP1;
	private BufferedReader inP1;
	private PrintWriter outP2;
	private BufferedReader inP2;

	Frage fragen[]= new Frage[4];

	public Spiel(Spieler spieler1,Spieler spieler2,Frage fragen[]) {
		this.spieler1 = spieler1;
		this.spieler2 = spieler2;
		this.fragen = fragen;
	}


    @SuppressWarnings("empty-statement")
	public void run() {

		int punkte1 =0;
		int punkte2 =0;

		//Abluaf Spieler 1
		
		Socket socket1 = spieler1.getSocket(); 
		try {
			outP1 = new PrintWriter(new OutputStreamWriter(socket1.getOutputStream(), "UTF-8"), true);
			inP1 = new BufferedReader(new InputStreamReader(socket1.getInputStream(), "UTF-8"));
		} catch(Exception X) {}//Initialiesierung1
		
		
		for(int i=0; i<10; i++) {
			outP1.write(fragen[i].getFrageMitAntworten());
			try {
				
				while(inP1.ready() == false);
				int a =	Integer.parseInt(inP1.readLine());
				if (fragen[i].istRichtig(a)) {
					outP1.write("richtig");
					punkte1++;}
				else {
					int r =fragen[i].getLoesung();
					outP1.write("falsch Richtig ist"+ r ); 
				}
			} catch (Exception e) {
			}
		}

		//Ablauf für Spieler 2
		Socket socket2 = spieler2.getSocket();
		try {
			outP2 = new PrintWriter(new OutputStreamWriter(socket2.getOutputStream(), "UTF-8"), true);
			inP2 = new BufferedReader(new InputStreamReader(socket2.getInputStream(), "UTF-8"));
		} catch(Exception X) {}//Initialiesierung1
		
		for(int i=0; i<10; i++) {
			outP2.write(fragen[i].getFrageMitAntworten());
			try {
				
				while(inP2.ready() == false);
				int a =	Integer.parseInt(inP2.readLine());
				if (fragen[i].istRichtig(a)) {
					outP2.write("richtig");
					punkte2++;}
				else {
					int r =fragen[i].getLoesung();
					outP2.write("falsch Richtig ist"+ r ); 
				}
			} catch (Exception e) {
			}
		}
		//Ergebnis / Auswertung

		if(punkte1 < punkte2) {
			outP1.write("Du hast gewonnen");
			spieler1.erhoeheAnzahlSiege();
			outP2.write("Du hast verloren");
		}
		else if(punkte2< punkte1) {
			outP2.write("Du hast gewonnen");
			spieler2.erhoeheAnzahlSiege();
			outP1.write("Du hast verloren");
		}
		else {
			outP1.write("Es ist Unendschieden");
			outP2.write("Es ist Unendschieden");
		}


	}
}





