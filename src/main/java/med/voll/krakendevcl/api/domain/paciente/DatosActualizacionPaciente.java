package med.voll.krakendevcl.api.domain.paciente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import med.voll.krakendevcl.api.domain.direccion.DatosDireccion;

/**
 * DTO para la actualización de datos de un paciente.
 * Permite modificar parcialmente la información (nombre, teléfono, dirección).
 * El ID es obligatorio para localizar el registro.
 */
public record DatosActualizacionPaciente(
                @NotNull Long id,
                String nombre,
                String telefono,
                @Valid DatosDireccion direccion) {
}