package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.ConsultaRepository;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;

/**
 * Validador que verifica si el médico seleccionado ya tiene otra consulta
 * programada en el mismo horario.
 *
 * Esta regla de negocio impide que un mismo médico pueda atender dos consultas
 * simultáneamente.
 */

@Component
public class ValidadorMedicoConOtraConsultaEnElMismoHorario implements ValidadorDeConsultas{

    @Autowired
    private ConsultaRepository repository;

    /**
     * Valida si el médico tiene otra consulta en la misma fecha y hora.
     *
     * @param datos Los datos de la reserva de la consulta, que incluyen el ID del
     *              médico y la fecha/hora.
     * @throws ValidationException Si el médico ya tiene una consulta asignada para
     *                             ese horario específico.
     */
    public void validar(DatosReservaConsulta datos) {
        var medicoTieneOtraConsultaEnElMismoHorario = repository.existsByMedicoIdAndFecha(datos.idMedico(),
                datos.fecha());

        if (medicoTieneOtraConsultaEnElMismoHorario) {
            throw new ValidationException("Medico ya tiene otra consulta agendada para ese horario");
        }
    }
}
