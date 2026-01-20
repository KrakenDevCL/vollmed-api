package med.voll.krakendevcl.api.domain.medico;

import jakarta.validation.constraints.NotNull;
import med.voll.krakendevcl.api.domain.direccion.DatosDireccion;

/**
 * DTO para la actualización de datos de un médico.
 * 
 * Contiene el ID (obligatorio para identificar el registro) y los campos
 * susceptibles de cambio.
 * No todos los campos son obligatorios, permitiendo actualizaciones parciales.
 */
public record DatosActualizacionMedico(
        @NotNull Long id,
        String nombre,
        String telefono,
        DatosDireccion direccion) {

}
