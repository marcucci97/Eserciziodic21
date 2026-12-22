package eserciziodic21;
import java.util.Scanner;

public class Studente extends Persona implements Certificato {
	
	public Studente(String nome, String cognome, int annoDiNascita, int classe, char sezione, String matricola, int annoRilascio, String cognomeMedico) {
		
	super(nome, cognome, annoDiNascita);
	setAnnoDiNascita(annoDiNascita);
	setClasse(classe);
	setSezione(sezione);
	setMatricola(matricola);
	setAnnoRilascio(annoRilascio);
	setCognomeMedico(cognomeMedico);
	}
	
	public Studente() {}
	
	private int classe;
	private char sezione;
	private String matricola;
	private int annoRilascio;
	private String cognomeMedico;
	
	
	Scanner S = new Scanner(System.in);
	Scanner N = new Scanner(System.in);
	
	
	//inizio incapsulamento
	
	@Override
	public void setAnnoDiNascita(int annoDiNascita) {
		//regola: minore di 2016, maggiore di 2010
		boolean ancora = true;
		
		do {
			if (annoDiNascita > 2010 && annoDiNascita < 2016) {
				this.annoDiNascita = annoDiNascita;
				ancora = false;
			} else {
				System.out.println("Anno di nascita non valido!");
				System.out.println("Inserisci l'anno di nascita: ");
				annoDiNascita = N.nextInt();
			}
		} while(ancora);
	}

	@Override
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
				System.out.println("Classe inserita incorrettamente!");
				System.out.println("Inserisci l'anno di frequetazione (1,2,3,4,5): ");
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
					this.sezione = sezione;
					ancora = false;
					break;
				default:
					System.out.println("Sezione inserita incorrettamente!");
					System.out.println("Inserisci la sezione (A,B,C): ");
					sezione = S.nextLine().toUpperCase().charAt(0);
			}
				
		} while(ancora);
	}
	
	public char getSezione() {
		return sezione;
	}
	
	public void setMatricola(String matricola) {
		//regola: 6 caratteri composta dalle ultime due cifre dell'anno di nascita, da un numero progressivo di tre cifre e dalla sezione frequentata
		//esempio: 18088B - (18)studente del 2018, (B)iscritto in sezione B, (088)88° come numero progressivo).
		
		//recuperare le ultime due cifre dell'anno di nascita
		//recuperare la sezione di iscrizione
		//recuperare l'indice di progressione ma con quale criterio?...
	}
	
	public String matricola() {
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
					System.out.println("Anno di rilascio non valido!");
					System.out.println("Inserisci l'anno di rilascio (MIN 2024/ MAX 2026): ");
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
		//regola : nome da controllare se è con lettere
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
