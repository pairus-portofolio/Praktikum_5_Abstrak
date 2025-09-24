public class Employee extends Sortable {
    protected String name;
    protected double salary;
    protected int hireDay, hireMonth, hireYear;

    public Employee(String n, double s, int day, int month, int year) {
        name = n;
        salary = s;
        hireDay = day;
        hireMonth = month;
        hireYear = year;
    }

    public void raiseSalary(double byPercent) {
        salary *= 1 + byPercent / 100;
    }

    public int hireYear() {
        return hireYear;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " " + salary + " " + hireYear;
    }

    @Override
    public int compare(Sortable b) {
        Employee eb = (Employee) b;
        return Double.compare(this.salary, eb.salary);
    }
}
