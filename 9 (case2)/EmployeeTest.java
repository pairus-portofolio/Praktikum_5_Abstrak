public class EmployeeTest {
    public static void main(String[] args) {
        Sortable[] staff = new Sortable[5];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        staff[3] = new Manager("John Smith", 4000000, 1, 5, 1995, 1000000);
        staff[4] = new Manager("Alice Brown", 3500000, 1, 6, 1994, 500000);

        System.out.println("Before sorting:");
        for (Sortable s : staff) System.out.println(s);

        Sortable.shell_sort(staff);

        System.out.println("\nAfter sorting (ascending by total salary):");
        for (Sortable s : staff) System.out.println(s);
    }
}
