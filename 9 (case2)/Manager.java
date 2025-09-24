public class Manager extends Employee {
    private double bonus;

    public Manager(String n, double s, int day, int month, int year, double b) {
        super(n, s, day, month, year);
        bonus = b;
    }

    @Override
    public double getSalary() {
        return super.getSalary() + bonus;
    }

    @Override
    public String toString() {
        return name + " " + getSalary() + " " + hireYear + " (Manager)";
    }

    @Override
    public int compare(Sortable b) {
        double thisTotal = this.getSalary();
        double otherTotal;

        if (b instanceof Manager) {
            otherTotal = ((Manager) b).getSalary();
        } else {
            otherTotal = ((Employee) b).getSalary();
        }

        return Double.compare(thisTotal, otherTotal);
    }
}
