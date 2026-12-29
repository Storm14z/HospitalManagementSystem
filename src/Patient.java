public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, double initialBalance) {
        this(name, age, "Not assigned", initialBalance);
    }

    public Patient(String name, int age, String diagnosis, double initialBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidAmount(initialBalance) ? initialBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean isValidAmount(double value) {
        return Double.isFinite(value) && value > 0.0;
    }

    public String getDiagnosis() { return diagnosis; }
    public double getBalance() { return outstandingBalance; }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) return false;
        this.diagnosis = diagnosis.trim();
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) return false;
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', balance=" + outstandingBalance + "}";
    }
}