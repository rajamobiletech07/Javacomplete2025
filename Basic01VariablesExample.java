public class Basic01VariablesExample {

    static String gender = "FEMALE";

    

    public static void main(String[] args) {
        System.out.println("Gender1:"+gender);
        testMethod();
        System.out.println("Gender2:"+gender);
    }


    public static void testMethod() {
        int age = 20;
        System.out.println(age);
        System.out.println("Gender3:"+gender);
        gender = "MALE";
        System.out.println("Gender4:"+gender);
    }
    
}
