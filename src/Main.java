import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        clovek Karel = new clovek("Karel", "Novak", 30, true);
        Karel.AddSourozence("eva");
        Karel.AddSourozence("Adam");

        System.out.println(Karel.getNumSourozence());
    }
}
