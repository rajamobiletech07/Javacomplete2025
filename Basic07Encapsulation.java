public class Basic07Encapsulation {
    public static void main(String[] args) {
        
        Student yogaStudent = new Student("Yoga", 23, "ECE");
        System.out.println(yogaStudent);
        System.out.println("My Student Name:"+yogaStudent.getStudentName());
    }    
}
