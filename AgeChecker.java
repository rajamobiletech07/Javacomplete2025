public class AgeChecker {

    static Integer movieAgeLimit = 15;

    public static void checkAge(Integer age) {
        if(age > 15)  {
            System.out.println("Your Eligible to watch Movie");
        } else {
            System.out.println("Your are kid, Yuo should not watch movie");
        }
    }
    
}
