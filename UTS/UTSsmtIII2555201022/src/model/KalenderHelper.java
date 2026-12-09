/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.TreeSet;

public class KalenderHelper {
    private static final Locale LOKAL_ID = new Locale("id", "ID");
    private static final DateTimeFormatter PARSER_STRICT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static LocalDate validasiTanggal(String teksTanggal) {
        try {
            LocalDate tgl = LocalDate.parse(teksTanggal.trim(), PARSER_STRICT);
            return (tgl.getYear() >= 2000 && tgl.getYear() <= 2100) ? tgl : null;
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static String getNamaHariIndo(LocalDate tgl) {
        return tgl.getDayOfWeek().getDisplayName(TextStyle.FULL, LOKAL_ID);
    }

    public static void cetakDaftarTanggal(TreeSet<LocalDate> daftarTgl, boolean modeBlok) {
        String blnThnSeb = "";
        for (LocalDate t : daftarTgl) {
            String bt = t.getMonth().getDisplayName(TextStyle.FULL, LOKAL_ID) + " " + t.getYear();
            if (!bt.equals(blnThnSeb)) {
                if (!blnThnSeb.isEmpty()) System.out.print(modeBlok ? ")\n" : ") ");
                System.out.print(modeBlok ? "    " + bt + "\n    (" : bt + " (");
                System.out.print(t.getDayOfMonth());
                blnThnSeb = bt;
            } else {
                System.out.print(", " + t.getDayOfMonth());
            }
        }
        System.out.print(modeBlok ? ")\n" : ")");
    }
}