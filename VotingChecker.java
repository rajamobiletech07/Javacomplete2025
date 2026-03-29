public class VotingChecker {

    final  Integer adultAge = 18;

    static {
        System.out.println("VotingChecker - calling static block");
        System.out.println("VotingChecker - calling static block1");
    }

    public VotingChecker() {
        System.out.println("Votting checker - constructor calling");
    }

    public void checkVoting(Integer age) {
        if(age >= adultAge)  {
            System.out.println("Your Eligible to vote");
        } else {
            System.out.println("Your are kid");
        }
        int score = calcAgeScore(age);
        System.out.println(score);
    }

    private int calcAgeScore(Integer age) {
        return age - 18;
    }
    
}
