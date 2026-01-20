package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;
import med.voll.krakendevcl.api.domain.medico.MedicoRepository;

/**
 * Validador que verifica si el médico seleccionado se encuentra activo en el
 * sistema.
 * 
 * Esta regla de negocio asegura que no se agenden citas con médicos que han
 * sido dados de baja
 * o están inactivos.
 */

@Component
public class ValidadorMedicoActivo implements ValidadorDeConsultas {

    @Autowired
    private MedicoRepository repository;

    /**
     * Valida si el médico está activo.
     * 
     * Si no se especifica un ID de médico en los datos de reserva, la validación se
     * omite
     * (posiblemente porque el médico es opcional o se selecciona automáticamente).
     * 
     * @param datos Los datos de la reserva, incluyendo el ID del médico.
     * @throws ValidationException Si el médico existe pero está marcado como
     *                             inactivo.
     */
    public void validar(DatosReservaConsulta datos) {
        if (datos.idMedico() == null) {
            return;
        }

        var medicoEstaActivo = repository.findActivoById(datos.idMedico());
        if (!medicoEstaActivo) {
            throw new ValidationException("Consulta no puede ser reservada con medico inactivo");
        }
    }
}
