package ItertatorDesignPattern;

public interface EmployeeCollection {
    void addEmployee(Employee employee);
    void removeEmployeeById(String employeeId);
    EmployeeIterator iterator();
}
