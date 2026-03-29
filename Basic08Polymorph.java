public class Basic08Polymorph {
    public static void main(String[] args) {

        // Calcaulator application addtion function

        // 4+5 = 9
        // 3.4+5.6 = 9.0
        // 1233453499453123+234234234 =394983458239498 Long
        // 12393345.3453123+234.234234 =39498345.8239498 Double
        Calculator calc = new Calculator();
        int z = calc.addition(4, 5);
        System.out.println(z);


        System.out.println(calc.addition(10, 20));
        System.out.println(calc.addition(45.67, 23.34));
        System.out.println(calc.addition(1233453499453123l, 234234234l));


    }

    
}
