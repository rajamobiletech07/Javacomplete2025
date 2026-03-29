public class Employee {

    private String employeeName;
    Integer age;
    String designation;
    Long salary;
    String region;
    //Assume 50 more properties..

    // Default constructor
    public Employee() {

        System.out.println("Default constructor calling");
    }

    // Parameterised constructor with 5 parameter
    public Employee(String employeeName, Integer age, String designation, Long salary, String region) {
        this(employeeName, age, designation, salary);
        this.region = region;
        System.out.println("Parameterised constructor calling with region param");
    }

    // Parameterised constructor  with 4 parameter
    public Employee(String employeeName, Integer age, String designation, Long salary) {
        System.out.println("Parameterised constructor calling with 4 parameter");
        this.employeeName = employeeName;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }
    

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public void setSalary(Long salary) {
        this.salary = salary;
    }


    public String getEmployeeName() {
        return employeeName;
    }
    public Integer getAge() {
        return age;
    }
    public String getDesignation() {
        return designation;
    }
    public Long getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee [employeeName=" + employeeName + ", age=" + age + ", designation=" + designation + ", salary="
                + salary + ", region=" + region + "]";
    }


    

    
    
}
