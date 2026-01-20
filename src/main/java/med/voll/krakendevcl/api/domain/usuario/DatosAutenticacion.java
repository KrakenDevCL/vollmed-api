package med.voll.krakendevcl.api.domain.usuario;

/**
 * DTO para almacenar los datos de autenticación del usuario.
 * 
 * @param login      Nombre de usuario o identificador.
 * @param contrasena Clave de acceso.
 */
public record DatosAutenticacion(String login, String contrasena) {

}
