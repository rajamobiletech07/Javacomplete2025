public class Basic04FinalExample {
    static {
            System.out.println("calling static block");
    }

    public static void main(String[] args) {


       System.out.println("Start running main method");
       VotingChecker votingChecker = new VotingChecker();
       
       // Check voting method can be called from object 
       votingChecker.checkVoting(21);
    

       // Check age method can be called from class 
       AgeChecker.checkAge(12);
       System.out.println(AgeChecker.movieAgeLimit);
    }
}
