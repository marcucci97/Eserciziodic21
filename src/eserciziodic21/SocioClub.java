package eserciziodic21;

import java.util.Scanner;

public class SocioClub implements Certificato{
	public SocioClub(String nome, String cognome, int annoRilascio, String cognomeMedico) {
		
	setNome(nome);
	setCognome(cognome);	
	setAnnoRilascio(annoRilascio);
	setCognomeMedico(cognomeMedico);
	}
	
	public SocioClub() {}
	
	private String nome;
	private String cognome;
	private int annoRilascio;
	private String cognomeMedico;
	
	
	Scanner S = new Scanner(System.in);
	Scanner N = new Scanner(System.in);
	
	
	//inizio incapsulamento
	
	public void setNome(String nome) {
		//regola : nome da controllare se è con lettere
		boolean ancora = true;
		
		do {
			if (nome != null && !nome.trim().isEmpty() && nome.matches("[a-zA-Z ]+")) {
				this.nome = nome.trim();
				ancora = false;
			} else {
				System.out.println("Nome non valido!");
				System.out.println("Inserisci il nome: ");
				nome = S.nextLine();
			}
		} while(ancora);
	}
	
	public String getNome() {
		return nome;
	}

	
	public void setCognome(String cognome) {
		//regola : cognome uguale per nome
		boolean ancora = true;
		
		do {
			if (cognome != null && !cognome.trim().isEmpty() && cognome.matches("[a-zA-Z ]+")) {
				this.cognome = cognome.trim();
				ancora = false;
			} else {
				System.out.println("Cognome non valido!");
				System.out.println("Inserisci il cognome: ");
				cognome = S.nextLine();
			}
		} while(ancora);
	}
	
	public String getCognome() {
		return cognome;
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

