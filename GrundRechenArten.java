package Uebungen;

import javax.swing.*;

public class GrundRechenArten {
    public static void main(String[]args){

        int zahl1 = 16;
        int zahl2 = 4;
        final double PI = 3.14;

        JOptionPane.showMessageDialog(
                null,
                "Ergebnis der Addition: " + (zahl1 + zahl2) + "\n" +
                         "Ergebnis der Subtraction: " + (zahl1 - zahl2) + "\n" +
                         "Ergebnis der Multiplikation: " + (zahl1 * zahl2) + "\n" +
                         "Ergebnis der Division: " + (zahl1 / zahl2) + "\n" +
                        "Multiplikation mit Konstante: " + (zahl1 * PI),
                "Ergebnisse",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}
