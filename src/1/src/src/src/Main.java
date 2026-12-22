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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choix;
        do {
            System.out.println("\n1.Ajouter 2.Afficher 3.Moyenne 4.Supprimer 0.Quitter");
            choix = sc.nextLine().trim();
            switch (choix) {
                case "0" -> System.out.println("Au revoir");
                default -> System.out.println("Choix indisponible");
            }
        } while (!choix.equals("0"));
    }
}
    

