package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.CourseRegistration;

public class RegistrationDAO {

    public void insertRegistration(CourseRegistration registration)
            throws SQLException {

        String sql = """
                INSERT INTO registrations
                (student_id, student_name, course_code, course_name,
                 semester, registration_date)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, registration.getStudentId());
            statement.setString(2, registration.getStudentName());
            statement.setString(3, registration.getCourseCode());
            statement.setString(4, registration.getCourseName());
            statement.setString(5, registration.getSemester());
            statement.setDate(
                    6,
                    Date.valueOf(registration.getRegistrationDate())
            );

            statement.executeUpdate();
        }
    }

    public List<CourseRegistration> getAllRegistrations()
            throws SQLException {

        List<CourseRegistration> registrations =
                new ArrayList<>();

        String sql = """
                SELECT registration_id,
                       student_id,
                       student_name,
                       course_code,
                       course_name,
                       semester,
                       registration_date
                FROM registrations
                ORDER BY registration_id
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                CourseRegistration registration =
                        new CourseRegistration(
                                resultSet.getInt("registration_id"),
                                resultSet.getString("student_id"),
                                resultSet.getString("student_name"),
                                resultSet.getString("course_code"),
                                resultSet.getString("course_name"),
                                resultSet.getString("semester"),
                                resultSet
                                    .getDate("registration_date")
                                    .toLocalDate()
                        );

                registrations.add(registration);
            }
        }

        return registrations;
    }
}