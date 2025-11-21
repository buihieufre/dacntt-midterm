package ItertatorDesignPattern;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeCollectionImpl implements EmployeeCollection {
    private final List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        employees.add(employee);
    }

    @Override
    public void removeEmployeeById(String employeeId) {
        if (employeeId == null) {
            return;
        }
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            if (employeeId.equals(iterator.next().getId())) {
                iterator.remove();
                break;
            }
        }
    }

    @Override
    public EmployeeIterator iterator() {
        return new EmployeeIteratorImpl(employees);
    }
}
