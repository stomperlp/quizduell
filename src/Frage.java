import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Frage{

	private String frage;
	private String[] antworten;
	private int loesung;

	public void Frage(String frage, String antw[], int loes) {
		this.frage = frage;
		this.antworten = antw;
		this.loesung = loes;

	}

	public boolean istRichtig(int antwort) {
		return antwort == loesung;

	}

	public int getLoesung() {
		return loesung;
	}

	public String getFrageMitAntworten() {

		return frage + ", " + Arrays.toString(antworten);

	}

}