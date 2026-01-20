package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import java.time.DayOfWeek;

import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;

/**
 * Validador que verifica si el horario seleccionado está dentro del horario de
 * atención de la clínica.
 * 
 * Regla de negocio: La clínica atiende de lunes a sábado, de 07:00 a 19:00
 * horas.
 */

@Component
public class ValidadorFueraHorarioConsultas implements ValidadorDeConsultas {

    /**
     * Valida si la fecha y hora de la consulta están dentro del horario laboral.
     * 
     * @param datos Los datos de la reserva.
     * @throws ValidationException Si la fecha es domingo o la hora está fuera del
     *                             rango de atención (antes de las 7:00 o después de
     *                             las 18:00).
     */
    public void validar(DatosReservaConsulta datos) {
        var fechaConsulta = datos.fecha();
        var domingo = fechaConsulta.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        var horarioAntesDeAperturaClinica = fechaConsulta.getHour() < 7;
        var horarioDespuesDeCierreClinica = fechaConsulta.getHour() > 18;

        if (domingo || horarioAntesDeAperturaClinica || horarioDespuesDeCierreClinica) {
            throw new ValidationException("Horario seleccionado fuera del horario de atención de la clinica");
        }
    }
}
