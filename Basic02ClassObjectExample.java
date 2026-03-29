public class Basic02ClassObjectExample {

    public static void main(String[] args) {

        Employee yogasriEmployee = new Employee();
        yogasriEmployee.setEmployeeName("Yoga");
        // yogasriEmployee.employeeName = "Yoga";
        yogasriEmployee.age = 23;
        yogasriEmployee.designation= "SE";
        yogasriEmployee.salary=100000l;

        Employee chinnaEmployee = new Employee();
        chinnaEmployee.setEmployeeName("chinnadurai");
        chinnaEmployee.age = 24;
        chinnaEmployee.designation= "SSE";
        chinnaEmployee.salary=200000l;

        System.out.println(yogasriEmployee);
        System.out.println(chinnaEmployee);

    }
    
}
