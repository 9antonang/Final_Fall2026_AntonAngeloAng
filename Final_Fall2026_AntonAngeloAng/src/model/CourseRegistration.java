package model;

import java.time.LocalDate;

public class CourseRegistration {

    private int registrationId;
    private String studentId;
    private String studentName;
    private String courseCode;
    private String courseName;
    private String semester;
    private LocalDate registrationDate;

    public CourseRegistration(
            int registrationId,
            String studentId,
            String studentName,
            String courseCode,
            String courseName,
            String semester,
            LocalDate registrationDate) {

        this.registrationId = registrationId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.semester = semester;
        this.registrationDate = registrationDate;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getSemester() {
        return semester;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
}