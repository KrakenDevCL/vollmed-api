package med.voll.krakendevcl.api.domain.consulta;

import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) para exponer los detalles de una consulta médica.
 * <p>
 * Este record se utiliza para devolver la información confirmada de una cita
 * en las respuestas de la API.
 * </p>
 *
 * @param id         Identificador único de la consulta generada.
 * @param idMedico   Identificador del médico asignado.
 * @param idPaciente Identificador del paciente.
 * @param fecha      Fecha y hora programada para la cita.
 */
public record DatosDetalleConsulta(
                Long id,
                Long idMedico,
                Long idPaciente,
                LocalDateTime fecha) {

    public DatosDetalleConsulta(Consulta consulta) {
        this(consulta.getId(), consulta.getMedico().getId(), consulta.getPaciente().getId(), consulta.getFecha());
    }

}
