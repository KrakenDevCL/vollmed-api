package med.voll.krakendevcl.api.domain.consulta;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import med.voll.krakendevcl.api.domain.medico.Especialidad;

/**
 * DTO (Data Transfer Object) con la información requerida para agendar una
 * consulta.
 * <p>
 * Contiene los datos ingresados por el cliente y las validaciones necesarias
 * para garantizar la integridad de la reserva.
 * </p>
 *
 * @param idMedico     ID del médico deseado (Opcional). Si es null, el sistema
 *                     puede asignar uno aleatorio disponible.
 * @param idPaciente   ID del paciente que solicita la cita (Obligatorio).
 * @param fecha        Fecha y hora futura deseada para la consulta
 *                     (Obligatorio).
 * @param especialidad Especialidad médica requerida (Obligatorio si no se
 *                     selecciona médico).
 */
public record DatosReservaConsulta(
        Long idMedico,
        @NotNull Long idPaciente,
        @NotNull @Future LocalDateTime fecha,
        Especialidad especialidad) {

}
