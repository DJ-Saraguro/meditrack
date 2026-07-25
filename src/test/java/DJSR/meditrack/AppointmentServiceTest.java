package DJSR.meditrack;

import DJSR.meditrack.model.Appointment;
import DJSR.meditrack.service.AppointmentService;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_flujoNormal_debeEmitirSoloLasTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void findById_idInexistente_debeRetornarError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("Z99");

        // Assert
        StepVerifier.create(resultado)
                .expectError(IllegalArgumentException.class)
                .verify();
    }
}