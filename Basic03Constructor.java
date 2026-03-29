public class Basic03Constructor {

    public static void main(String[] args) {
        Employee yogasriEmployee = new Employee("Yoga", 23, "SE", 100000l);

        Employee chinnaEmployee = new Employee("chinnadurai", 24, "SSE", 200000l);

        Employee kaliEmployee = new Employee("Kali", 21, "Architect", 500000l, "India");

        System.out.println(yogasriEmployee);
        System.out.println(chinnaEmployee);
        System.out.println(kaliEmployee);
    }
    
}
