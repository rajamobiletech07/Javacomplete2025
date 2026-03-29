public class Basic05Operators {
    public static void main(String[] args) {

        // a++ -> a = a+1
        // a-- -> a = a-1
        // ++a -> a+1 = a

        int a = 5;
        String result  = (a == 5) ? "Five" : "Not Five";
        System.out.println(result);

        a += 10;
        System.out.println(a);

    }
    
}
