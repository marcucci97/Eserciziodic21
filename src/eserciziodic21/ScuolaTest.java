package eserciziodic21;
import java.util.ArrayList;
import java.util.Scanner;

public class ScuolaTest {
	
//mi servono tre case: STUDENTE, DOCENTE, SOCIOCLUB, 
		
		//STUDENTE: inserisci nome, inserisci cognome, inserisci la data di nascita, la classe, la sezione e certificato medico e lo salvi tutto nell'indice corrispondente dell'arraylist di inserimento che poi dovrà essere stampata.
		//DOCENTE: nome, cognome, anno di nascita, materia stesso discorso.
		//SOCIOCLUB: nome, cognome, certificato medico.
	public static void main(String[] args) {
		
		Scanner S = new Scanner(System.in);
		Scanner N = new Scanner(System.in);
		
		ArrayList<Studente> studenti = new ArrayList<Studente>();
		ArrayList<Docente> docenti = new ArrayList<Docente>();
		ArrayList<SocioClub> sociClub = new ArrayList<SocioClub>();
		boolean ancora = true;
		int scelta;
		
		System.out.println("Benvenuto/a nel registro elettronico!");
		
		do {
			System.out.println();
			System.out.println("1. Inserisci uno studente");
			System.out.println("2. Inserisci un docente");
			System.out.println("3. Inserisci un socio del Club di Pallavolo");
			System.out.println("4. Riepilogo lista");
			System.out.println("5. Chiudi/Salva registro");
			System.out.println();
			scelta = N.nextInt();
			
			switch (scelta) {
			case 1:
				Studente stud = new Studente();

				System.out.print("Inserisci il nome dello studente: ");
				stud.setNome(S.nextLine().trim());

				System.out.print("Inserisci il cognome: ");
				stud.setCognome(S.nextLine().trim());

				System.out.print("Inserisci l'anno di nascita: ");
				stud.setAnnoDiNascita(N.nextInt());

				System.out.print("Inserisci la classe (1,2,3,4,5): ");
				stud.setClasse(N.nextInt());

				System.out.print("Inserisci la sezione (A,B,C): ");
				stud.setSezione(S.nextLine().toUpperCase().charAt(0));
				
				System.out.print("Inserisci anno di rilascio certificato medico: ");
				stud.setAnnoRilascio(N.nextInt());
				
				System.out.print("Inserisci il cognome del Dottore: ");
				stud.setCognomeMedico(S.nextLine().trim());

				studenti.add(stud); // l'oggetto incapsulato va nell'ArrayList
				System.out.println("Hai inserito " + stud.getNome() + " " + stud.getCognome() + " della classe " + stud.getClasse() + " sezione " + stud.getSezione() + " con successo nella lista degli Studenti!");
				break;

			case 2:
				Docente doc = new Docente();

				System.out.print("Inserisci il nome dello docente: ");
				doc.setNome(S.nextLine().trim());

				System.out.print("Inserisci il cognome: ");
				doc.setCognome(S.nextLine().trim());

				System.out.print("Inserisci l'anno di nascita: ");
				doc.setAnnoDiNascita(N.nextInt());

				System.out.print("Inserisci la materia gestita: ");
				doc.setMateria(S.nextLine().trim());

				docenti.add(doc); // l'oggetto incapsulato va nell'ArrayList
				System.out.println("Hai inserito " + doc.getNome() + " " + doc.getCognome() + " Professore di " + doc.getMateria() + " con successo nella lista dei Docenti!");
				break;
						
			case 3:
				SocioClub socio = new SocioClub();

				System.out.print("Inserisci il nome del tesserato: ");
				socio.setNome(S.nextLine().trim());

				System.out.print("Inserisci il cognome: ");
				socio.setCognome(S.nextLine().trim());

				System.out.print("Inserisci anno di rilascio certificato medico: ");
				socio.setAnnoRilascio(N.nextInt());
				
				System.out.print("Inserisci il cognome del Dottore: ");
				socio.setCognomeMedico(S.nextLine().trim());

				sociClub.add(socio); // l'oggetto incapsulato va nell'ArrayList
				System.out.println("Hai inserito " + socio.getNome() + " " + socio.getCognome() + " con successo nella lista Soci del Club di Pallavolo!");
				break;

			case 4:
				//QUI MI SERVE IL DISPLAY DELLE VARIE CLASSI
				break;

			case 5:
				System.out.print("Chiusura e salvataggio dati del registro...");
				ancora = false;
				break;

			default:
				System.out.println("Scelta non valida!");
			}	
		} while (ancora);
		
		S.close();
		N.close();
		System.exit(0);
		
	}

}
