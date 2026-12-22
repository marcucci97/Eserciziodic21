package eserciziodic21;

import java.util.Scanner;

public abstract class Persona {
	
	public Persona (String nome, String cognome, int annoDiNascita) {
		setNome(nome);
		setCognome(cognome);
		setAnnoDiNascita(annoDiNascita);	
	}
	
	public Persona () {}
		private String nome;
		private String cognome;
		protected int annoDiNascita;
	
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
	
	public abstract void setAnnoDiNascita(int annoDiNascita);
	
	public abstract int getAnnoDiNascita();
	
	//fine incapsulamento
	
}
