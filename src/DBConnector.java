import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class DBConnector {
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/student_registry";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Caf0060*"; // Update this with your password

    public static Connection createConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL, DB_USER, DB_PASSWORD);
    }

    public static void initializeDatabase() {
        String tableCreationQuery = """
            CREATE TABLE IF NOT EXISTS student_records (
                student_id INT AUTO_INCREMENT PRIMARY KEY,
                full_name VARCHAR(120) NOT NULL,
                email_address VARCHAR(180) UNIQUE NOT NULL,
                student_age INT NOT NULL,
                department VARCHAR(120) NOT NULL
            )
            """;

        try (Connection connection = createConnection();
             var statement = connection.prepareStatement(tableCreationQuery)) {
            statement.executeUpdate();
            System.out.println("Database initialized successfully.");
        } catch (SQLException exception) {
            System.err.println("Database initialization failed: " + exception.getMessage());
        }
    }
}