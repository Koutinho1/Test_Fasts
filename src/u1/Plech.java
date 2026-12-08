package u1;

import java.util.ArrayList;
import java.util.Scanner;

public class Plech {
    static void main() {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> plechy = new ArrayList<>();

        plechy.add("Perníčky");
        plechy.add("Připálené");
        plechy.add("Připálené");
        plechy.add("Rohlíčky");
        plechy.add("Vosí hnízda");
        plechy.add("Zkušební várka");

        plechy.add(1, "Linecké");

        plechy.set(plechy.size() -1, "Kokosky");

        for (int i = plechy.size()-1; i >= 0; i--) {
            if(plechy.get(i).equals("Připálené"))
                plechy.remove(i);
        }
        System.out.println(plechy);
    }
}
