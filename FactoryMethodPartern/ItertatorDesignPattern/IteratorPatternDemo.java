package ItertatorDesignPattern;

public class IteratorPatternDemo {
    public static void main(String[] args) {
        EmployeeCollection employeeCollection = new EmployeeCollectionImpl();

        employeeCollection.addEmployee(new Employee("E001", "Nguyen Van A", "Kinh doanh"));
        employeeCollection.addEmployee(new Employee("E002", "Tran Thi B", "Nhan su"));
        employeeCollection.addEmployee(new Employee("E003", "Le Van C", "Ky thuat"));
        employeeCollection.addEmployee(new Employee("E004", "Pham Thi D", "Marketing"));

        System.out.println("Danh sach nhan vien hien tai:");
        printEmployees(employeeCollection.iterator());

        System.out.println("\nXoa nhan vien co ID E002 ...\n");
        employeeCollection.removeEmployeeById("E002");

        System.out.println("Danh sach sau khi xoa:");
        printEmployees(employeeCollection.iterator());
    }

    private static void printEmployees(EmployeeIterator iterator) {
        iterator.reset();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
