package application;

import java.time.LocalDate;
import java.util.List;

import Thread.RegistrationLoader;
import database.RegistrationDAO;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.CourseRegistration;

public class Main extends Application {

    private TextField studentIdField;
    private TextField studentNameField;
    private TextField courseCodeField;
    private TextField courseNameField;

    private ComboBox<String> semesterComboBox;
    private DatePicker registrationDatePicker;

    private TableView<CourseRegistration> registrationTable;
    private Label statusLabel;

    private final RegistrationDAO registrationDAO =
            new RegistrationDAO();

    @Override
    public void start(Stage primaryStage) {

        // Main layout required by the exam
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // ---------- TITLE ----------

        Label titleLabel =
                new Label("Student Course Registration System");

        titleLabel.setFont(
                Font.font("Arial", FontWeight.BOLD, 24)
        );

        BorderPane.setAlignment(titleLabel, Pos.CENTER);
        BorderPane.setMargin(
                titleLabel,
                new Insets(0, 0, 20, 0)
        );

        root.setTop(titleLabel);

        // ---------- FORM ----------

        // GridPane required by the exam
        GridPane formGrid = new GridPane();

        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(10));

        studentIdField = new TextField();
        studentNameField = new TextField();
        courseCodeField = new TextField();
        courseNameField = new TextField();

        semesterComboBox = new ComboBox<>();

        semesterComboBox.getItems().addAll(
                "Fall",
                "Winter",
                "Summer"
        );

        registrationDatePicker =
                new DatePicker(LocalDate.now());

        formGrid.add(new Label("Student ID:"), 0, 0);
        formGrid.add(studentIdField, 1, 0);

        formGrid.add(new Label("Student Name:"), 0, 1);
        formGrid.add(studentNameField, 1, 1);

        formGrid.add(new Label("Course Code:"), 0, 2);
        formGrid.add(courseCodeField, 1, 2);

        formGrid.add(new Label("Course Name:"), 0, 3);
        formGrid.add(courseNameField, 1, 3);

        formGrid.add(new Label("Semester:"), 0, 4);
        formGrid.add(semesterComboBox, 1, 4);

        formGrid.add(
                new Label("Registration Date:"),
                0,
                5
        );

        formGrid.add(registrationDatePicker, 1, 5);

        // ---------- BUTTONS ----------

        Button registerButton =
                new Button("Register Student");

        Button viewButton =
                new Button("View Registrations");

        HBox buttonBox =
                new HBox(15, registerButton, viewButton);

        buttonBox.setAlignment(Pos.CENTER);

        formGrid.add(buttonBox, 0, 6, 2, 1);

        // ---------- STATUS ----------

        statusLabel = new Label();

        formGrid.add(statusLabel, 0, 7, 2, 1);

        // ---------- TABLE ----------

        registrationTable = new TableView<>();

        TableColumn<CourseRegistration, Integer> idColumn =
                new TableColumn<>("ID");

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "registrationId"
                )
        );

        TableColumn<CourseRegistration, String>
                studentIdColumn =
                new TableColumn<>("Student ID");

        studentIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentId")
        );

        TableColumn<CourseRegistration, String>
                studentNameColumn =
                new TableColumn<>("Student Name");

        studentNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("studentName")
        );

        TableColumn<CourseRegistration, String>
                courseCodeColumn =
                new TableColumn<>("Course Code");

        courseCodeColumn.setCellValueFactory(
                new PropertyValueFactory<>("courseCode")
        );

        TableColumn<CourseRegistration, String>
                courseNameColumn =
                new TableColumn<>("Course Name");

        courseNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("courseName")
        );

        TableColumn<CourseRegistration, String>
                semesterColumn =
                new TableColumn<>("Semester");

        semesterColumn.setCellValueFactory(
                new PropertyValueFactory<>("semester")
        );

        TableColumn<CourseRegistration, LocalDate>
                dateColumn =
                new TableColumn<>("Registration Date");

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>(
                        "registrationDate"
                )
        );

        registrationTable.getColumns().addAll(
                idColumn,
                studentIdColumn,
                studentNameColumn,
                courseCodeColumn,
                courseNameColumn,
                semesterColumn,
                dateColumn
        );

        registrationTable.setPrefHeight(300);

        // ---------- CENTER ----------

        BorderPane contentPane = new BorderPane();

        contentPane.setTop(formGrid);
        contentPane.setCenter(registrationTable);

        BorderPane.setMargin(
                registrationTable,
                new Insets(20, 0, 0, 0)
        );

        root.setCenter(contentPane);

        // ---------- EVENTS ----------

        registerButton.setOnAction(event ->
                registerStudent());

        viewButton.setOnAction(event ->
                loadRegistrations());

        // ---------- WINDOW ----------

        Scene scene = new Scene(root, 950, 700);

        primaryStage.setTitle(
                "Student Course Registration System"
        );

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void registerStudent() {

        try {

            String studentId =
                    studentIdField.getText().trim();

            String studentName =
                    studentNameField.getText().trim();

            String courseCode =
                    courseCodeField.getText().trim();

            String courseName =
                    courseNameField.getText().trim();

            String semester =
                    semesterComboBox.getValue();

            LocalDate registrationDate =
                    registrationDatePicker.getValue();

            // ---------- VALIDATION ----------

            if (studentId.isEmpty()
                    || studentName.isEmpty()
                    || courseCode.isEmpty()
                    || courseName.isEmpty()) {

                statusLabel.setText(
                        "Please complete all student and "
                        + "course information."
                );

                return;
            }

            if (semester == null) {

                statusLabel.setText(
                        "Please select a semester."
                );

                return;
            }

            if (registrationDate == null) {

                statusLabel.setText(
                        "Please select a registration date."
                );

                return;
            }

            // ---------- CREATE MODEL ----------

            CourseRegistration registration =
                    new CourseRegistration(
                            0,
                            studentId,
                            studentName,
                            courseCode,
                            courseName,
                            semester,
                            registrationDate
                    );

            // ---------- INSERT ----------

            registrationDAO.insertRegistration(
                    registration
            );

            statusLabel.setText(
                    "Student registered successfully."
            );

            clearFields();

        } catch (Exception e) {

            statusLabel.setText(
                    "Registration failed: "
                    + e.getMessage()
            );
        }
    }

    private void loadRegistrations() {

        statusLabel.setText(
                "Loading registrations..."
        );

        RegistrationLoader loader =
                new RegistrationLoader(
                        registrationDAO,
                        this::displayRegistrations,
                        this::displayError
                );

        Thread backgroundThread =
                new Thread(loader);

        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    private void displayRegistrations(
            List<CourseRegistration> registrations) {

        registrationTable.getItems().clear();
        registrationTable.getItems().addAll(
                registrations
        );

        statusLabel.setText(
                "Registrations loaded successfully."
        );
    }

    private void displayError(String message) {
        statusLabel.setText(message);
    }

    private void clearFields() {

        studentIdField.clear();
        studentNameField.clear();
        courseCodeField.clear();
        courseNameField.clear();

        semesterComboBox.setValue(null);

        registrationDatePicker.setValue(
                LocalDate.now()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}