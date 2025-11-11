package Uebungen;

import javax.swing.*;

public class RechteckBerechnen {
    public static void main(String[]args){
        double zahl1, zahl2, umfang, flaeche;
        String einheit, stringUmfang, stringFlaeche;

         zahl1 = Double.parseDouble(JOptionPane.showInputDialog("Bitte geben Sie die Länge ein:"));
         zahl2 = Double.parseDouble(JOptionPane.showInputDialog("Bitte geben Sie die Breite ein:"));
         einheit = JOptionPane.showInputDialog("Bitte geben Sie die Masseinheit ein:");

         umfang = (zahl1 + zahl2) * 2;
         flaeche = zahl1 * zahl2;
         stringUmfang = String.format("%.2f", umfang);
         stringFlaeche = String.format("%.2f", flaeche);

         JOptionPane.showMessageDialog(
                 null,
                 "Die eingegebene Länge beträgt: " + zahl1 + einheit + ".\n" +
                          "Die eingegebene Breite beträgt: " + zahl2 + einheit + ".\n" +
                          "Der Umfang beträgt: " + stringUmfang + einheit + ".\n" +
                          "Die Fläche beträgt: " + stringFlaeche + einheit + "²",
                 "Ausgabe",
                 JOptionPane.PLAIN_MESSAGE
         );
    }
}
