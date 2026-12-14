package Thread;

import java.util.List;
import java.util.function.Consumer;

import database.RegistrationDAO;
import javafx.application.Platform;
import model.CourseRegistration;

public class RegistrationLoader implements Runnable {

    private final RegistrationDAO registrationDAO;
    private final Consumer<List<CourseRegistration>> onSuccess;
    private final Consumer<String> onError;

    public RegistrationLoader(
            RegistrationDAO registrationDAO,
            Consumer<List<CourseRegistration>> onSuccess,
            Consumer<String> onError) {

        this.registrationDAO = registrationDAO;
        this.onSuccess = onSuccess;
        this.onError = onError;
    }

    @Override
    public void run() {

        try {

            List<CourseRegistration> registrations =
                    registrationDAO.getAllRegistrations();

            Platform.runLater(() ->
                    onSuccess.accept(registrations));

        } catch (Exception e) {

            Platform.runLater(() ->
                    onError.accept(
                            "Unable to load registrations: "
                            + e.getMessage()
                    )
            );
        }
    }
}