package Uebungen;

import javax.swing.*;

public class MinutenInSekunden {
    public static void main(String[]args){

        int minute, sekunde;
        minute = Integer.parseInt(JOptionPane.showInputDialog("Bitte gib die Anzahl der Minuten ein: "));
        sekunde = minute * 60;
        JOptionPane.showMessageDialog(null, minute + " Minuten sind " + sekunde + " Sekunden.", "Antwort", JOptionPane.PLAIN_MESSAGE);
    }
}
