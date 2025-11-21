import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * JDBCSingleton - Singleton Pattern cho việc quản lý kết nối JDBC.
 * Sử dụng double-checked locking để đảm bảo thread-safe và chỉ tạo một instance duy nhất.
 */
public class JDBCSingleton {
    private static volatile JDBCSingleton instance;
    private Connection connection;

    // Thông tin kết nối mẫu (thay bằng cấu hình phù hợp với môi trường của bạn)
    private static final String URL = "jdbc:mysql://localhost:3306/quanlyhaisan";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private JDBCSingleton() {
        // private constructor để ngăn tạo instance bên ngoài
    }

    public static JDBCSingleton getInstance() {
        if (instance == null) {
            synchronized (JDBCSingleton.class) {
                if (instance == null) {
                    instance = new JDBCSingleton();
                }
            }
        }
        return instance;
    }

    /**
     * Trả về kết nối JDBC duy nhất.
     * Nếu chưa có, sẽ tạo mới (lazy initialization).
     */
    public Connection getConnection() {
        if (connection == null) {
            synchronized (JDBCSingleton.class) {
                if (connection == null) {
                    connection = createConnection();
                }
            }
        }
        return connection;
    }

    /**
     * Đóng kết nối hiện tại (nếu có).
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Đã đóng kết nối JDBC.");
            } catch (SQLException e) {
                System.err.println("Không thể đóng kết nối: " + e.getMessage());
            } finally {
                connection = null;
            }
        }
    }

    /**
     * Demo execute query: nếu không có DB thật, sẽ mô phỏng kết quả.
     */
    public void executeSampleQuery(String sql) {
        Connection conn = getConnection();
        if (conn == null) {
            System.out.println("[DEMO] Không có kết nối thật. In ra câu lệnh: " + sql);
            return;
        }
        try (Statement statement = conn.createStatement()) {
            System.out.println("Thực thi câu lệnh SQL: " + sql);
            String res = String.valueOf(statement.execute(sql));
            System.out.println(res);
        } catch (SQLException e) {
            System.err.println("Không thể thực thi câu lệnh: " + e.getMessage());
        }
    }

    private Connection createConnection() {
        try {
            System.out.println("Tạo kết nối JDBC tới: " + URL);
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Không thể kết nối tới DB: " + e.getMessage());
            return null;
        }
    }
}
