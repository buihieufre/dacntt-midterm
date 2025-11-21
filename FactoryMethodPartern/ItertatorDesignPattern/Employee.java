package ItertatorDesignPattern;

public class Employee {
    private final String id;
    private final String name;
    private final String department;

    public Employee(String id, String name, String department) {
        if (id == null || name == null || department == null) {
            throw new IllegalArgumentException("Employee fields cannot be null");
        }
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return String.format("Employee{id='%s', name='%s', department='%s'}", id, name, department);
    }
}
