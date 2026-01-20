package med.voll.krakendevcl.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import med.voll.krakendevcl.api.domain.usuario.DatosAutenticacion;
import med.voll.krakendevcl.api.domain.usuario.Usuario;
import med.voll.krakendevcl.api.infra.security.DatosTokenJWT;
import med.voll.krakendevcl.api.infra.security.TokenService;

/**
 * Controlador para manejar el proceso de autenticación de usuarios.
 */
@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    /**
     * Endpoint para iniciar sesión.
     * Recibe las credenciales, verifica la autenticación usando el
     * AuthenticationManager
     * y retorna un token (JWT en futuras implementaciones).
     *
     * @param datos DTO con el login y contraseña del usuario.
     * @return ResponseEntity con el estado de la autenticación.
     */
    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                datos.login(),
                datos.contrasena());
        var autenticacion = manager.authenticate(authenticationToken);

        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
