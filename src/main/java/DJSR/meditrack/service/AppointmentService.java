package DJSR.meditrack.service;

import DJSR.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AppointmentService {

    public Flux<Appointment> getValidAppointments() {
        return Flux.just(
                        new Appointment("A1", "Carlos Vera", "Cardiologia", 50.0, List.of("carlos@mail.com")),
                        new Appointment("A2", "Ana Lopez", "Pediatria", 45.0, List.of("ana@mail.com")),
                        new Appointment("A3", "Luis Torres", "Traumatologia", 0.0, List.of("luis@mail.com")), // Inválida (costo = 0)
                        new Appointment("A4", "Marta Ruiz", "Dermatologia", 60.0, List.of("marta@mail.com")),
                        new Appointment("A5", "Pedro Leon", "Neurologia", 80.0, List.of()) // Inválida (sin correos)
                )
                // filter: Evalúa la regla de negocio dejando pasar únicamente las citas con costo mayor a 0 y lista de correos no vacía.
                .filter(cita -> cita.getCostUsd() > 0 && !cita.getNotifyEmails().isEmpty())

                // map: Transforma cada elemento del flujo sin alterar la inmutabilidad, estandarizando la especialidad en mayúsculas.
                .map(cita -> new Appointment(
                        cita.getId(),
                        cita.getPatientName(),
                        cita.getSpecialty().toUpperCase(),
                        cita.getCostUsd(),
                        cita.getNotifyEmails()
                ))

                // defaultIfEmpty: Garantiza la emisión de una cita genérica en caso de que el filtro descarte todos los elementos.
                .defaultIfEmpty(new Appointment("A0", "Paciente Generico", "GENERAL", 1.0, List.of("admin@meditrack.com")));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                .filter(cita -> cita.getId().equals(id))
                .next()
                // switchIfEmpty: Maneja la ausencia del elemento emitiendo un error reactivo, evitando llamadas bloqueantes o condicionales imperativos.
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Cita no encontrada")));
    }
}