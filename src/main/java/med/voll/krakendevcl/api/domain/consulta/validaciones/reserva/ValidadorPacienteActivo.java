package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;
import med.voll.krakendevcl.api.domain.paciente.PacienteRepository;

/**
 * Validador que comprueba si el paciente seleccionado está activo en la base de
 * datos.
 * 
 * Regla de negocio: No se pueden agendar consultas para pacientes que han sido
 * desactivados.
 */

@Component
public class ValidadorPacienteActivo implements ValidadorDeConsultas{

    @Autowired
    private PacienteRepository repository;

    /**
     * Valida el estado activo del paciente.
     * 
     * @param datos Los datos de la reserva con el ID del paciente.
     * @throws ValidationException Si el paciente no está activo en el sistema.
     */
    public void validar(DatosReservaConsulta datos) {
        var pacienteEstaActivo = repository.findActivoById(datos.idPaciente());
        if (!pacienteEstaActivo) {
            throw new ValidationException("Consulta no puede ser reservada con paciente inactivo");
        }
    }
}
