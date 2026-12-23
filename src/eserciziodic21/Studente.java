package eserciziodic21;
import java.util.Scanner;

public class Studente extends Persona implements Certificato {
	
	public Studente(String nome, String cognome, int annoDiNascita, int classe, char sezione, String matricola, int annoRilascio, String cognomeMedico) {
		
	super(nome, cognome);
	setAnnoDiNascita(annoDiNascita);
	setClasse(classe);
	setSezione(sezione);
	creaMatricola();
	setAnnoRilascio(annoRilascio);
	setCognomeMedico(cognomeMedico);
	
	}
	
	public Studente() {}
	
	private int classe;
	private char sezione;
	public String matricola;
	private int annoRilascio;
	private String cognomeMedico;
	private static int contatore = 0;
	
	
	Scanner S = new Scanner(System.in);
	Scanner N = new Scanner(System.in);
	
	
	//inizio incapsulamento
	
	public boolean setAnnoDiNascita(int annoDiNascita) {
		//regola: minore di 2022, maggiore di 2016
		
		if (annoDiNascita >= 2016 && annoDiNascita <= 2022) {
	        this.annoDiNascita = annoDiNascita;
	        return true; // valido
	    } else {
	        System.out.println("Anno di nascita non valido! Operazione annullata.");
	        return false; //errato - nel main mi riporterà all'inizio del do-while
	    }
	}
	
	public int getAnnoDiNascita() {
		return annoDiNascita;
	}


	public void setClasse(int classe) {
		//regola: scelta tra 1°,2°,3°,4°,5° anno
		boolean ancora = true;
		
		do {
			if (classe >= 1 && classe <= 5) {
				this.classe = classe;
				ancora = false;
			} else {
				System.out.println("Classe inserita incorrettamente! (1,2,3,4,5)");
				System.out.println("Inserisci la classe: ");
				classe = N.nextInt();
			}
		} while(ancora);
	}
	
	public int getClasse() {
		return classe;
	}
	
	public void setSezione(char sezione) {
		//regola: scelta tra sezione A,B,C
		boolean ancora = true;
		
		do {
			
			switch(sezione) {
				case 'A':
				case 'B':
				case 'C':
				case 'D':
					this.sezione = sezione;
					ancora = false;
					break;
				default:
					System.out.println("Sezione inserita incorrettamente! (A,B,C,D)");
					System.out.println("Inserisci la sezione: ");
					sezione = S.nextLine().toUpperCase().charAt(0);
			}
				
		} while(ancora);
	}
	
	public char getSezione() {
		return sezione;
	}
	
	
	public void creaMatricola() {
		//regola: 6 caratteri composta dalle ultime due cifre dell'anno di nascita, da un numero progressivo di tre cifre e dalla sezione frequentata
		//esempio: 18088B - (18)studente del 2018, (B)iscritto in sezione B, (088)88° come numero progressivo).
		
		contatore++; // aumenta di 1 per ogni nuovo studente

		// formatta il contatore su 3 cifre con gli zeri davanti (es. 1 -> "001", 88 -> "088")
		String progressivo = String.format("%03d", contatore);

		// 												ultime 2 cifre + 3 cifre contatore + sezione
		this.matricola = Integer.toString(this.annoDiNascita).substring(2) + progressivo + this.sezione;
	}
	
	
	public String getMatricola() {
		return matricola;
	}

	@Override
	public void setAnnoRilascio(int annoRilascio) {
		//regola: tra il 2024 e il 2026
		boolean ancora = true;
				
			do {
				if (annoRilascio >= 2024 && annoRilascio <= 2026) {
					this.annoRilascio = annoRilascio;
					ancora = false;
				} else {
					System.out.println("Anno di rilascio non valido! (MIN 2024 MAX 2026)");
					System.out.println("Inserisci l'anno di rilascio: ");
					annoRilascio = N.nextInt();
				}
			} while(ancora);
	}

	@Override
	public int getAnnoRilascio() {
		return annoRilascio;
	}

	@Override
	public void setCognomeMedico(String cognomeMedico) {
		//regola : nome da controllare se è con lettere normali
		boolean ancora = true;
		
		do {
			if (cognomeMedico != null && !cognomeMedico.trim().isEmpty() && cognomeMedico.matches("[a-zA-Z ]+")) {
				this.cognomeMedico = cognomeMedico.trim();
				ancora = false;
			} else {
				System.out.println("Cognome del Dottore non valido!");
				System.out.println("Inserisci il cognome del Dottore: ");
				cognomeMedico = S.nextLine();
			}
		} while(ancora);	
	}

	@Override
	public String getCognomeMedico() {
		return cognomeMedico;
	}
}
