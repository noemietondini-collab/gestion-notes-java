/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

public class Note {
    private final String matiere;
    private final double valeur;
    private final double coefficient;

    public Note(String matiere, double valeur, double coefficient) {
        this.matiere = matiere;
        this.valeur = valeur;
        this.coefficient = coefficient;
    }

    public double getValeur() { return valeur; }
    public double getCoefficient() { return coefficient; }

    @Override
    public String toString() {
        return matiere + " : " + valeur + "/20 (coef " + coefficient + ")";
    }
}