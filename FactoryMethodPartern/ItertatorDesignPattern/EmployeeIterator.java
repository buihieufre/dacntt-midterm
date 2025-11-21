package ItertatorDesignPattern;

public interface EmployeeIterator {
    boolean hasNext();
    Employee next();
    void reset();
}
