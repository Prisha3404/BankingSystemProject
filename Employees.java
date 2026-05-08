// Employees demonstrates Association with Bank
public class Employees {
    private String employeeId;
    private String name;

    public Employees(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    // Example action: approve a loan for a customer
    public void approveLoan(Customer customer) {
        System.out.println(name + " approved a loan for " + customer.getName());
    }
}