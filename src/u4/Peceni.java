package u4;

import java.util.Arrays;

public class Peceni {
    public static void main(String[] args) {
        String[] vysledek = zaznamOPeceni("Perníčky", 12);
        System.out.println(Arrays.toString(vysledek));
    }
    public static String[] zaznamOPeceni(String druh, int minuty) {

        StringBuffer cukrovinky = new StringBuffer();
        cukrovinky.append(druh).append(" | ").append(minuty).append(" min ");

        String puvodni = cukrovinky.toString();

        cukrovinky.insert(0, "HOTOVO: ");
        cukrovinky.append("!");
        String upraveny = cukrovinky.toString();

        return new String[]{puvodni, upraveny};
    }
}
