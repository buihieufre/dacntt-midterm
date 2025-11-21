public class Main {
    public static void main(String[] args) {
        JDBCSingleton jdbc1 = JDBCSingleton.getInstance();
        JDBCSingleton jdbc2 = JDBCSingleton.getInstance();

        System.out.println("Cùng một instance? " + (jdbc1 == jdbc2));

        jdbc1.executeSampleQuery("SELECT * FROM haisan LIMIT 5");
        // jdbc2.executeSampleQuery("UPDATE users SET status = 'ACTIVE' WHERE id = 1");

        jdbc1.closeConnection();
    }
}
