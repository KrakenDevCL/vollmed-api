package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;

/**
 * Validador que asegura que la consulta se reserve con una anticipación mínima.
 * 
 * Regla de negocio: Las consultas deben programarse con al menos 30 minutos de
 * anticipación.
 */

@Component
public class ValidadorConsultaConAnticipacion implements ValidadorDeConsultas {

    /**
     * Valida que la antelación de la reserva cumpla con el mínimo requerido.
     * 
     * @param datos Los datos de la reserva, incluyendo la fecha y hora de la
     *              consulta.
     * @throws ValidationException Si la consulta se intenta agendar con menos de 30
     *                             minutos de antelación.
     */
    @Override
    public void validar(DatosReservaConsulta datos) {
        var ahora = LocalDateTime.now();
        var fechaConsulta = datos.fecha();
        var diferenciaEnMinutos = Duration.between(ahora, fechaConsulta).toMinutes();

        if (diferenciaEnMinutos < 30) {
            throw new ValidationException("Horario seleccionado con menos de 30 minutos de anticipación");
        }
    }
}
