package u3;

import java.util.ArrayList;
import java.util.Arrays;

public class Stitek {
    public static void main(String[] args) {
        ArrayList<String> stavCukrovatek = new ArrayList<>(Arrays.asList(
                "Pernicek","Kokoska", null, "Vosí hnízda","Rohlíčky", " "
        ));
        System.out.println(stitek(stavCukrovatek));
    }
    public static String stitek (ArrayList<String> cukrovi){
        ArrayList<String> krabice = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < cukrovi.size(); i++) {
            String cukrovicko = cukrovi.get(i);

            if (cukrovicko == null){
                continue;
            }

            String ocistovac = cukrovicko.trim();
            if (ocistovac.isEmpty()){
                continue;
            }

            if (!krabice.contains(ocistovac)){
                krabice.add(ocistovac);
            }
        }
        if (krabice.isEmpty()){
            return "Krabice je prazna..";
        }
        sb.append("Náplň krabice:");
        for (int i = 0; i < krabice.size(); i++) {
            if (i > 0){
                sb.append(" / ");
            }
            sb.append(krabice.get(i));
        }
        return sb.toString();
    }
}
