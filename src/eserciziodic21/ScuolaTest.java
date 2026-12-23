package eserciziodic21;
import java.util.ArrayList;
import java.util.Scanner;

public class ScuolaTest {
	
//mi servono tre arraylist: STUDENTE, DOCENTE, SOCIOCLUB, 
		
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
		char scelta2;
		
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
				if (!stud.setAnnoDiNascita(N.nextInt())) {
			        break; 
			    }

				System.out.print("Inserisci la classe (1,2,3,4,5): ");
				stud.setClasse(N.nextInt());

				System.out.print("Inserisci la sezione (A,B,C,D): ");
				stud.setSezione(S.nextLine().toUpperCase().charAt(0));
				
				stud.creaMatricola();
				
				System.out.print("Inserisci anno di rilascio certificato medico: ");
				stud.setAnnoRilascio(N.nextInt());
				
				System.out.print("Inserisci il cognome del Dottore: ");
				stud.setCognomeMedico(S.nextLine().trim());

				studenti.add(stud); // l'oggetto incapsulato va nell'ArrayList
				System.out.println("Hai inserito " + stud.getNome() + " " + stud.getCognome() + " della classe " + stud.getClasse() + " sezione " + stud.getSezione() + " con successo nella lista degli Studenti!");
				break;

			case 2:
				Docente doc = new Docente();

				System.out.print("Inserisci il nome del docente: ");
				doc.setNome(S.nextLine().trim());

				System.out.print("Inserisci il cognome: ");
				doc.setCognome(S.nextLine().trim());

				System.out.print("Inserisci l'anno di nascita: ");
				if (!doc.setAnnoDiNascita(N.nextInt())) {
			        break; 
			    }

				doc.setMateria();

				docenti.add(doc);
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

				sociClub.add(socio);
				System.out.println("Hai inserito " + socio.getNome() + " " + socio.getCognome() + " con successo nella lista Soci del Club di Pallavolo!");
				break;

			case 4:
				
				System.out.println();
				System.out.println("S. Lista Studenti");
				System.out.println("D. Lista Docenti");
				System.out.println("C. Lista Soci Club");
				System.out.println("T. Lista Generale");
				System.out.println();
				scelta2 = S.nextLine().trim().toUpperCase().charAt(0);

				switch (scelta2) {
				case 'S':
					System.out.println("_____________Lista Studenti_____________");
					if (studenti.isEmpty()) {
						System.out.println("Nessuno studente inserito in lista.");
					} else {
						for (Studente s : studenti) {
							System.out.println("Studente " + s.getNome() + " " + s.getCognome() + " dell'anno " + s.getAnnoDiNascita() + " classe " + s.getClasse() +s.getSezione() + ". Matricola " + s.getMatricola() + ". Certificato anno " + s.getAnnoRilascio() + " del Dr. " + s.getCognomeMedico()+ ".");
						}
					}
					break;
				case 'D':
					System.out.println("_____________Lista Docenti_____________");
					if (docenti.isEmpty()) {
						System.out.println("Nessun docente inserito in lista.");
					} else {
						for (Docente d : docenti) {
							System.out.println("Docente " + d.getNome() + " " + d.getCognome() + " dell'anno " + d.getAnnoDiNascita() + " insegna " + d.getMateria()+ ".");
						}
					}
					break;
				case 'C':
					System.out.println("______Lista Soci Club di Pallavolo______");
					if (sociClub.isEmpty()) {
						System.out.println("Nessun socio inserito in lista.");
					} else {
						for (SocioClub c : sociClub) {
							System.out.println("Socio " + c.getNome() + " " + c.getCognome() + "con certificato anno " + c.getAnnoRilascio() + " del Dr. " + c.getCognomeMedico()+ ".");
						}
					}
					break;
				case 'T':
					System.out.println("_____________Lista Generale_____________");
				
					System.out.println("Studenti: ");
					for (Studente s : studenti) {
						System.out.println(s.getNome() + " " + s.getCognome() + " dell'anno " + s.getAnnoDiNascita() + " classe " + s.getClasse() +s.getSezione() + ". Matricola " + s.getMatricola() + ". Certificato anno " + s.getAnnoRilascio() + " del Dr. " + s.getCognomeMedico()+ ".");
					}
					
					System.out.println("Docenti: ");
					for (Docente d : docenti) {
						System.out.println(d.getNome() + " " + d.getCognome() + " dell'anno " + d.getAnnoDiNascita() + " insegna " + d.getMateria()+ ".");
					}
					
					System.out.println("Soci Club Pallavolo: ");
					for (SocioClub c : sociClub) {
						System.out.println(c.getNome() + " " + c.getCognome() + "con certificato anno " + c.getAnnoRilascio() + " del Dr. " + c.getCognomeMedico()+ ".");
					}
					break;
				default:
					System.out.println("Scelta sottomenù non valida!");
				} // chiude (scelta2)
				break; // fine case 4

			case 5:
				System.out.println("Chiusura e salvataggio dati del registro...");
				ancora = false;
				break;

			default:
				System.out.println("Scelta non valida!");
			} // chiude switch(scelta) 

		} while (ancora); // fine ciclo do-while

		S.close();
		N.close();
		System.exit(0);
	}
}

