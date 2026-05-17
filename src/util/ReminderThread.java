package util;

import database.AppointmentDAO;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import model.Appointment;

import java.time.LocalDate;
import java.util.List;

public class ReminderThread extends Thread {

    @Override
    public void run() {
        while (true) {
            try {
                List<Appointment> list = AppointmentDAO.getAllAppointments();
                String today = LocalDate.now().toString();

                for (Appointment a : list) {
                    if (a.getAppointmentTime() != null
                            && a.getAppointmentTime().startsWith(today)
                            && "BOOKED".equalsIgnoreCase(a.getStatus())) {

                        Platform.runLater(() -> {
                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
                            alert.setTitle("Appointment Reminder");
                            alert.setHeaderText("Upcoming Appointment");
                            alert.setContentText(
                                    "Reminder: You have an appointment today at "
                                            + a.getAppointmentTime()
                            );
                            alert.show();
                        });
                    }
                }

                Thread.sleep(600000); // every 10 minutes

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
