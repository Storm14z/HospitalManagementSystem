public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "General";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization) {
        this(name, age, specialization, 0.0);
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization.trim() : "General";
        this.salary = (Double.isFinite(salary) && salary >= 0.0) ? salary : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) return false;
        this.specialization = specialization.trim();
        return true;
    }

    public boolean setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0.0) return false;
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary + "}";
    }
}