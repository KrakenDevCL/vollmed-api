package med.voll.krakendevcl.api.domain.direccion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO para recibir los datos de la dirección con validaciones.
 * 
 * @NotBlank: Asegura que campos obligatorios como calle, ciudad, etc., no
 *            lleguen vacíos en el JSON.
 * @Pattern(regexp = "\\d{4,8}"): Asegura que el código postal tenga entre 4 y 8
 *                 dígitos numéricos.
 */
public record DatosDireccion(
                @NotBlank String calle,
                String numero,
                String complemento,
                @NotBlank String barrio,
                @NotBlank String ciudad,
                @NotBlank @Pattern(regexp = "\\d{4,8}") String codigo_postal,
                @NotBlank String estado) {

}
