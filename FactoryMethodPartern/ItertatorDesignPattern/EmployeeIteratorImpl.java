package ItertatorDesignPattern;

import java.util.List;

public class EmployeeIteratorImpl implements EmployeeIterator {
    private final List<Employee> employees;
    private int index = 0;

    public EmployeeIteratorImpl(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public boolean hasNext() {
        return index < employees.size();
    }

    @Override
    public Employee next() {
        if (!hasNext()) {
            throw new IllegalStateException("No more employees available");
        }
        return employees.get(index++);
    }

    @Override
    public void reset() {
        index = 0;
    }
}
