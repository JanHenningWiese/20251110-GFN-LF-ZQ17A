package Uebungen;

import javax.swing.*;

public class Ascii {
    public static void main(String[] args){

        String eingabe1 =JOptionPane.showInputDialog("Gib ein einzelnes Zeichen ein:");
        char zeichen1 = eingabe1.charAt(0);
        int ascii1 = (int) zeichen1;

        JOptionPane.showMessageDialog(
                null,
                "Der ASCII-Wert von " + zeichen1 + " ist " + ascii1,
                "ASCII-Wert",
                JOptionPane.PLAIN_MESSAGE
        );
        String eingabe2 =JOptionPane.showInputDialog("Gib noch ein einzelnes Zeichen ein:");
        char zeichen2 = eingabe2.charAt(0);
        int ascii2 = (int) zeichen2;
        int summe = ascii1 + ascii2;
        JOptionPane.showMessageDialog(
                null,
                "Die Summe der ASCII-Werte von " + ascii1 + " und " + ascii2 + " beträgt " + summe,
                "Summer der ASCII-Werte",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}
