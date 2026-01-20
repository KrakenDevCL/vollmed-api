package med.voll.krakendevcl.api.domain.medico;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.krakendevcl.api.domain.direccion.DatosDireccion;

/**
 * DTO (Data Transfer Object) implementado como un Record de Java.
 * Incluye validaciones con Bean Validation (Hibernate Validator).
 * 
 * @NotBlank: Valida que el campo no sea nulo y no esté vacío (longitud > 0
 *            después de trim).
 * @Email: Valida que el formato del string sea una dirección de correo
 *         electrónico válida.
 * @Pattern: Valida que el string coincida con la expresión regular dada (ej.
 *           solo dígitos, longitud específica).
 * @NotNull: Valida que el objeto no sea nulo.
 * @Valid: Indica que se deben validar recursivamente las propiedades del objeto
 *         anidado (en este caso, 'direccion').
 */
public record DatosRegistroMedico(
                @NotBlank String nombre,

                @NotBlank @Email String email,

                @NotBlank String telefono,

                @NotBlank @Pattern(regexp = "\\d{7,9}") String documento,

                @NotNull Especialidad especialidad,

                @NotNull @Valid DatosDireccion direccion) {

}
