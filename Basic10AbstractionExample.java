public class Basic10AbstractionExample {
    public static void main(String[] args) {
        MathCalc mathCalc = new MathCalc();
        System.out.println(mathCalc.percent(50));
        System.out.println(mathCalc.sub(30,20));


        Calculator calc = new Calculator();
        System.out.println(calc.percent(50));
        System.out.println(calc.sub(450,230));
    }
    
}
