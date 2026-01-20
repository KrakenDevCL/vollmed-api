package med.voll.krakendevcl.api.domain.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Repositorio para la gestión de la persistencia de la entidad Usuario.
 * Extiende de JpaRepository para proporcionar operaciones CRUD estándar.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario en la base de datos por su nombre de inicio de sesión
     * (login).
     *
     * @param login El nombre de usuario a buscar.
     * @return UserDetails objeto que contiene los detalles del usuario si se
     *         encuentra.
     */
    UserDetails findByLogin(String login);

}
