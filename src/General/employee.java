package General;

public class employee {

    protected int empid;      // accessible in subclass
    private String ename;     // private (not accessible directly in subclass)
    protected double basic;

    // Constructor
    public employee(int id, String name, double basic) {
        this.empid = id;
        this.ename = name;
        this.basic = basic;
    }

    // Public method to calculate earnings
    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
}
