import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class StudentService {

    public boolean createStudent(StudentRecord record) {
        String insertQuery = "INSERT INTO student_records (full_name, email_address, student_age, department) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(insertQuery)) {

            statement.setString(1, record.getFullName());
            statement.setString(2, record.getEmailAddress());
            statement.setInt(3, record.getStudentAge());
            statement.setString(4, record.getDepartment());

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException exception) {
            if (exception.getErrorCode() == 1062) {
                System.err.println("Registration failed: Email address already registered!");
            } else {
                System.err.println("Student creation error: " + exception.getMessage());
            }
            return false;
        }
    }

    public List<StudentRecord> retrieveAllStudents() {
        List<StudentRecord> studentList = new ArrayList<>();
        String selectQuery = "SELECT * FROM student_records ORDER BY student_id";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(selectQuery);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                StudentRecord record = new StudentRecord(
                        resultSet.getInt("student_id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("email_address"),
                        resultSet.getInt("student_age"),
                        resultSet.getString("department")
                );
                studentList.add(record);
            }

        } catch (SQLException exception) {
            System.err.println("Data retrieval error: " + exception.getMessage());
        }

        return studentList;
    }

    public StudentRecord findStudentById(int id) {
        String searchQuery = "SELECT * FROM student_records WHERE student_id = ?";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(searchQuery)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return new StudentRecord(
                        resultSet.getInt("student_id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("email_address"),
                        resultSet.getInt("student_age"),
                        resultSet.getString("department")
                );
            }

        } catch (SQLException exception) {
            System.err.println("Student search error: " + exception.getMessage());
        }

        return null;
    }

    public boolean modifyStudent(StudentRecord record) {
        String updateQuery = "UPDATE student_records SET full_name = ?, email_address = ?, student_age = ?, department = ? WHERE student_id = ?";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(updateQuery)) {

            statement.setString(1, record.getFullName());
            statement.setString(2, record.getEmailAddress());
            statement.setInt(3, record.getStudentAge());
            statement.setString(4, record.getDepartment());
            statement.setInt(5, record.getStudentId());

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException exception) {
            if (exception.getErrorCode() == 1062) {
                System.err.println("Update failed: Email address already in use!");
            } else {
                System.err.println("Student modification error: " + exception.getMessage());
            }
            return false;
        }
    }

    public boolean removeStudent(int id) {
        String deleteQuery = "DELETE FROM student_records WHERE student_id = ?";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(deleteQuery)) {

            statement.setInt(1, id);
            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException exception) {
            System.err.println("Student removal error: " + exception.getMessage());
            return false;
        }
    }

    public List<StudentRecord> findStudentsByName(String searchTerm) {
        List<StudentRecord> matchingStudents = new ArrayList<>();
        String searchQuery = "SELECT * FROM student_records WHERE full_name LIKE ? ORDER BY student_id";

        try (Connection connection = DBConnector.createConnection();
             PreparedStatement statement = connection.prepareStatement(searchQuery)) {

            statement.setString(1, "%" + searchTerm + "%");
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                StudentRecord record = new StudentRecord(
                        resultSet.getInt("student_id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("email_address"),
                        resultSet.getInt("student_age"),
                        resultSet.getString("department")
                );
                matchingStudents.add(record);
            }

        } catch (SQLException exception) {
            System.err.println("Search operation error: " + exception.getMessage());
        }

        return matchingStudents;
    }
}
