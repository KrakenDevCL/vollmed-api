package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.ConsultaRepository;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;

/**
 * Validador que impide agendar más de una consulta para el mismo paciente en el
 * mismo día.
 * 
 * Regla de negocio: Un paciente solo puede tener una consulta programada por
 * día.
 */

@Component
public class ValidadorPacienteSinOtraConsultaEnElMismoDia implements ValidadorDeConsultas{

    @Autowired
    private ConsultaRepository repository;

    /**
     * Valida si el paciente ya tiene otra consulta programada para la fecha
     * solicitada.
     * 
     * @param datos Los datos de la reserva.
     * @throws ValidationException Si el paciente ya tiene registrada una consulta
     *                             en el mismo día.
     */
    public void validar(DatosReservaConsulta datos) {
        var primerHorario = datos.fecha().withHour(7);
        var ultimoHorario = datos.fecha().withHour(18);
        var pacienteTieneOtraCitaConsultaEnElDia = repository.existsByPacienteIdAndFechaBetween(datos.idPaciente(),
                primerHorario, ultimoHorario);

        if (pacienteTieneOtraCitaConsultaEnElDia) {
            throw new ValidationException("Paciente ya tiene una consulta agendada para ese dia");
        }
    }
}
