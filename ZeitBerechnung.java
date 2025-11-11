package Uebungen;

import javax.swing.*;

public class ZeitBerechnung {
    public static void main(String[] args){

        long milli = Long.parseLong(JOptionPane.showInputDialog("Gib die Zeit in Millisekunden ein: "));
        long originalMilli = milli;

        long milliInSekunde = 1000;
        long milliInMinute = milliInSekunde * 60;
        long milliInStunde = milliInMinute * 60;
        long milliInTag = milliInStunde * 24;
        long milliInMonat = milliInTag * 30;
        long milliInJahr = milliInTag * 365;

        long jahr = milli / milliInJahr;
        milli %= milliInJahr;

        long monat = milli / milliInMonat;
        milli %= milliInMonat;

        long tag = milli / milliInTag;
        milli %= milliInTag;

        long stunde = milli / milliInStunde;
        milli %= milliInStunde;

        long minute = milli / milliInMinute;
        milli %= milliInMinute;

        long sekunde = milli / milliInSekunde;
        milli %= milliInSekunde;

        JOptionPane.showMessageDialog(
                null,
                originalMilli + " Millisekunden entsprechen:\n" + jahr + " Jahren, " + monat + " Monate, " + tag + " Tage, " + stunde + " Stunde, " + minute + " Minute, " + sekunde + " Sekunde" + milli + " Millisekunden.",
                "Zeit Berechnung",
                JOptionPane.PLAIN_MESSAGE
        );
    }
}
