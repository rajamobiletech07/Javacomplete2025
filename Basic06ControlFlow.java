import java.util.ArrayList;
import java.util.Date;

public class Basic06ControlFlow {

    public static void main(String[] args) {
        
        ArrayList<String> names = new ArrayList<>();
        names.add("Raja");
        names.add("King");
        names.add("Adhi");
        names.add("Kali");

        // for(int i=0; i<names.size(); i++) {
        //     System.out.println(names.get(i));
        // }

        for (String name : names) {
            System.out.println(name);
        }

    }
}