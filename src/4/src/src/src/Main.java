/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author noemi
 */

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Note> notes = new ArrayList<>();

    public static void main(String[] args) {
        String choix;
        do {
            System.out.println("\n1.Ajouter 2.Afficher 3.Moyenne 4.Supprimer 0.Quitter");
            choix = sc.nextLine().trim();
            switch (choix) {
                case "1" -> ajouter();
                case "2" -> afficher();
                case "3" -> moyenne();
                case "4" -> supprimer();
                case "0" -> System.out.println("Au revoir");
                default -> System.out.println("Choix indisponible");
            }
        } while (!choix.equals("0"));
    }

    private static void ajouter() {
        System.out.print("Matière : ");
        String matiere = sc.nextLine();
        double valeur = lireNombre("Note sur 20 : ", 0, 20);
        double coef = lireNombre("Coefficient : ", 0.5, 20);
        notes.add(new Note(matiere, valeur, coef));
    }

    private static void afficher() {
        if (notes.isEmpty()) System.out.println("Aucune note");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    private static void moyenne() {
        double total = 0, coefs = 0;
        for (Note n : notes) {
            total += n.getValeur() * n.getCoefficient();
            coefs += n.getCoefficient();
        }
        if (coefs == 0) System.out.println("Aucune note");
        else System.out.printf("Moyenne : %.2f/20%n", total / coefs);
    }

    private static double lireNombre(String message, double min, double max) {
        while (true) {
            System.out.print(message);
            try {
                double x = Double.parseDouble(sc.nextLine().replace(',', '.'));
                if (x >= min && x <= max) return x;
            } catch (NumberFormatException e) {
                // saisie non numérique : on redemande
            }
            System.out.println("Entre un nombre entre " + min + " et " + max);
        }
    }

    private static void supprimer() {
        afficher();
        if (notes.isEmpty()) return;
        int i = (int) lireNombre("Numéro à supprimer : ", 1, notes.size());
        notes.remove(i - 1);
    }
}