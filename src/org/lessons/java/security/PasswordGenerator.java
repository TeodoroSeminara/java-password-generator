package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il tuo nome");
        String nome = input.nextLine();

        System.out.println("Inserisci il tuo cognome");
        String cognome = input.nextLine();

        System.out.println("Inserisci il tuo colore preferito");
        String colore = input.nextLine();

        System.out.println("Inserisci il giorno in cui sei nato");
        int dataGiorno = input.nextInt();

        System.out.println("Inserisci il mese in cui sei nato");
        int dataMese = input.nextInt();

        System.out.println("Inserisci l'anno in cui sei nato");
        int dataAnno = input.nextInt();

        int sommaData = dataGiorno + dataMese + dataAnno;

        System.out.print("L'utente si chiama " + nome + " " + cognome + ", il suo colore preferito è: " + colore + ", ed è nato il " + dataGiorno + "/" + dataMese + "/" + dataAnno);

        System.out.println("La password Generata è: " + nome + "-" + cognome + "-" + colore + "-" + sommaData);

    }
}
