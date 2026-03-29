public class Student {

    private String studentName;
    private Integer age;
    private String department;

    public Student(String studentName, Integer age, String department) {
        this.studentName = studentName;
        this.age = age;
        this.department = department;
    }

    public String getStudentName() {
        return studentName;
    }

    public Integer getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Student [studentName=" + studentName + ", age=" + age + ", department=" + department + "]";
    } 

    
    
}
