package Uebungen;

import javax.swing.*;

public class ModuloBerechnung {
    public static void main(String[] args) {

       int zahl1 = Integer.parseInt(JOptionPane.showInputDialog("Gib die erste Zahl ein: "));
       int zahl2 = Integer.parseInt(JOptionPane.showInputDialog("Gib die zweite Zahl ein: "));
       int modulo = zahl1 % zahl2;

       JOptionPane.showMessageDialog(null,
               "Der Rest bei der Division von " + zahl1 + " durch " + zahl2 + " ist " + modulo,
               "Modulo",
               JOptionPane.PLAIN_MESSAGE
       );
    }
}
