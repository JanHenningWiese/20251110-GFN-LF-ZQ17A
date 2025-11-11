package Uebungen;

import javax.swing.*;

public class Niederschlagsmenge {
    public static void main(String[]args){

        double april = Double.parseDouble(JOptionPane.showInputDialog("Geben Sie die Niederschlagsmenge für APRIL in l/qm ein: "));
        double mai = Double.parseDouble(JOptionPane.showInputDialog("Geben Sie die Niederschlagsmenge für MAI in l/qm ein: "));
        double uni = Double.parseDouble(JOptionPane.showInputDialog("Geben Sie die Niederschlagsmenge für UNI in l/qm ein: "));

        double durchschnitt = (april + mai + uni) / 3;
        String ergebnis = String.format("%.2f", durchschnitt);

        JOptionPane.showMessageDialog(
                null,
                "Die Durchschnittliche Niederschlagsmenge beträgt: " + ergebnis + "l/qm.",
                "Durchschnittliche Niederschlagsmenge",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}
