package DJSR.meditrack;

import DJSR.meditrack.model.Appointment;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class AppointmentTest {

    @Test
    public void getNotifyEmails_modificarListaExterna_noAfectaInstancia() {
        // Arrange
        List<String> correos = new ArrayList<>();
        correos.add("test@mail.com");
        Appointment cita = new Appointment("1", "Juan", "General", 10.0, correos);

        // Act
        correos.add("hacker@mail.com");
        List<String> correosInternos = cita.getNotifyEmails();

        // Assert
        assertEquals("El tamaño interno de la lista no debe verse afectado por cambios externos", 1, correosInternos.size());
        assertNotSame("La lista expuesta no debe ser la misma referencia que la ingresada", correos, correosInternos);
    }

    @Test
    public void getters_valoresCorrectos_devuelvenLoQueRecibeConstructor() {
        // Arrange
        List<String> correos = List.of("test@mail.com");

        // Act
        Appointment cita = new Appointment("2", "Maria", "Pediatria", 25.0, correos);

        // Assert
        assertEquals("2", cita.getId());
        assertEquals("Maria", cita.getPatientName());
        assertEquals("Pediatria", cita.getSpecialty());
        assertEquals(Double.valueOf(25.0), cita.getCostUsd());
    }
}