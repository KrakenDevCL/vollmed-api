package med.voll.krakendevcl.api.domain.consulta;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para la gestión de entidades {@link Consulta}.
 * <p>
 * Hereda de {@link JpaRepository} para proporcionar métodos CRUD estándar
 * y facilitar la interacción con la base de datos para las citas médicas.
 * </p>
 */
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    /**
     * Verifica si existe una consulta agendada para un paciente específico dentro
     * de un rango horario.
     * <p>
     * Se utiliza para validar que un paciente no tenga más de una cita en el mismo
     * día.
     * </p>
     *
     * @param idPaciente    El ID del paciente.
     * @param primerHorario El inicio del rango de tiempo (ej. inicio del día).
     * @param ultimoHorario El fin del rango de tiempo (ej. final del día).
     * @return true si ya existe una consulta en ese rango, false de lo contrario.
     */
    boolean existsByPacienteIdAndFechaBetween(Long idPaciente, LocalDateTime primerHorario,
            LocalDateTime ultimoHorario);

    /**
     * Verifica si un médico ya tiene una consulta agendada en una fecha y hora
     * específicas.
     * <p>
     * Se utiliza para evitar conflictos de horario (doble reserva) para el mismo
     * médico.
     * </p>
     *
     * @param idMedico El ID del médico.
     * @param fecha    La fecha y hora exacta de la consulta.
     * @return true si el médico ya tiene una consulta en ese momento, false de lo
     *         contrario.
     */
    boolean existsByMedicoIdAndFecha(Long idMedico, LocalDateTime fecha);

}
