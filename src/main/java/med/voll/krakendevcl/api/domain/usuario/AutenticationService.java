package med.voll.krakendevcl.api.domain.usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica de autenticación de usuarios.
 * Implementa la interfaz UserDetailsService de Spring Security para cargar los
 * detalles del usuario.
 */
@Service
public class AutenticationService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repository;

    /**
     * Carga los detalles de un usuario basándose en su nombre de usuario.
     * Este método es utilizado por Spring Security durante el proceso de
     * autenticación.
     *
     * @param username El nombre de usuario (login) buscado.
     * @return UserDetails objeto que contiene la información del usuario
     *         autenticado.
     * @throws UsernameNotFoundException Si no se encuentra un usuario con el nombre
     *                                   proporcionado.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByLogin(username);
    }

}
