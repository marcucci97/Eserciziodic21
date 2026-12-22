package eserciziodic21;
import java.util.Scanner;

public class Docente extends Persona {
	
	public Docente(String nome, String cognome, int annoDiNascita, String materia) {
		
	super(nome, cognome, annoDiNascita);
	setAnnoDiNascita(annoDiNascita);
	setMateria(materia);
	}
	
	public Docente() {}
	
	private String materia;
	
	Scanner S = new Scanner(System.in);
	Scanner N = new Scanner(System.in);
	
	//inizio incapsulamento
	
	@Override
	public void setAnnoDiNascita(int annoDiNascita) {
		//regola: minore di 1995, maggiore di 1965
		boolean ancora = true;
		
		do {
			if (annoDiNascita > 1965 && annoDiNascita < 1995) {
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
	
	public void setMateria(String materia) {
		//regola: (materie valide) italiano, inglese, storia, geografia, matematica, scienze, tecnologia, musica, arte, motoria, educazione civica, religione
		boolean ancora = true;
		
		do {
			
			switch(materia) {
				case "italiano":
				case "inglese":
				case "storia":
				case "geografia":
				case "matematica":
				case "scienze":
				case "tecnologia":
				case "musica":
				case "arte":
				case "motoria":
				case "educazione civica":
				case "religione":	
					this.materia = materia;
					ancora = false;
					break;
				default:
					System.out.println("Materia inesistente!");
					System.out.println("Inserisci la materia: ");
					materia = S.nextLine();
			}
				
		} while(ancora);
	}
	
	public String getMateria() {
		return materia;
	}
}