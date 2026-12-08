package u5;

public class Kontrola {
    public static void main(String[] args) {
        System.out.println(zkontrolujStitek("Plech 7: [ZKOUŠKA] Perníček"));
        System.out.println(zkontrolujStitek("Plech 42: Linecké"));
    }
    public static String zkontrolujStitek(String text){
        StringBuffer kontrolnik = new StringBuffer(text);
        String zhotovenicko = "[ZKOUŠKA]";

        int indexik = kontrolnik.indexOf(zhotovenicko);
        if (indexik != -1){
            int konec = indexik + zhotovenicko.length();

            if (konec < kontrolnik.length() && kontrolnik.charAt(konec) == ' '){
                konec ++;
            }
            kontrolnik.delete(indexik, konec);
        }
        kontrolnik.append(" | ZABALENO");
        return kontrolnik.toString();
    }
}
