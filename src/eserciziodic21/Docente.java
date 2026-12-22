package eserciziodic21;
import java.util.Scanner;

public class Docente extends Persona {
	
	public Docente(String nome, String cognome, int annoDiNascita, String materia) {
		
	super(nome, cognome);
	setAnnoDiNascita(annoDiNascita);
	setMateria();
	}
	
	public Docente() {}
	
	private String materia;
	
	Scanner S = new Scanner(System.in);
	Scanner N = new Scanner(System.in);
	
	//inizio incapsulamento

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

	public int getAnnoDiNascita() {
		return annoDiNascita;
	}
	
	public void setMateria() {
		//regola: (materie valide) italiano, inglese, storia, geografia, matematica, scienze, tecnologia, musica, arte, motoria, educazione civica, religione
		boolean ancora = true;
		int scelta;
		
	    do {
	        System.out.println("Scegli la materia:");
	        System.out.println("1. italiano | 2. inglese | 3. storia | 4. geografia");
	        System.out.println("5. matematica | 6. scienze | 7. tecnologia | 8. musica");
	        System.out.println("9. arte | 10. motoria | 11. educazione civica | 12. religione");
	        scelta = N.nextInt();

	        switch (scelta) {
	            case 1:  this.materia = "italiano"; ancora = false; break;
	            case 2:  this.materia = "inglese"; ancora = false; break;
	            case 3:  this.materia = "storia"; ancora = false; break;
	            case 4:  this.materia = "geografia"; ancora = false; break;
	            case 5:  this.materia = "matematica"; ancora = false; break;
	            case 6:  this.materia = "scienze"; ancora = false; break;
	            case 7:  this.materia = "tecnologia"; ancora = false; break;
	            case 8:  this.materia = "musica"; ancora = false; break;
	            case 9:  this.materia = "arte"; ancora = false; break;
	            case 10: this.materia = "motoria"; ancora = false; break;
	            case 11: this.materia = "educazione civica"; ancora = false; break;
	            case 12: this.materia = "religione"; ancora = false; break;
	            default:
	                System.out.println("Numero inesistente! Riprova.");
	        }
	    } while (ancora);
	}
	
	public String getMateria() {
		return materia;
	}
}