package med.voll.krakendevcl.api.domain.paciente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.krakendevcl.api.domain.direccion.DatosDireccion;

/**
 * DTO para registrar un nuevo paciente.
 * 
 * Utiliza anotaciones de Bean Validation para asegurar la integridad de los
 * datos recibidos en la API.
 * 
 * @NotBlank: El campo no puede estar vacío.
 * @Email: Debe tener formato de correo electrónico.
 * @Pattern: Valida el formato del documento de identidad (7 a 9 dígitos).
 * @Valid: Valida en cascada el objeto direccion.
 */
public record DatosRegistroPaciente(
                @NotBlank String nombre,
                @NotBlank @Email String email,
                @NotBlank String telefono,
                @NotBlank @Pattern(regexp = "\\d{7,9}") String documento_identidad,
                @NotNull @Valid DatosDireccion direccion) {
}
