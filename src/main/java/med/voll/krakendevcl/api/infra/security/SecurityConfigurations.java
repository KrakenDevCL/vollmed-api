package med.voll.krakendevcl.api.infra.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Clase de configuración de seguridad para la aplicación.
 * Define las reglas de seguridad, como la política de sesión y los beans
 * necesarios para la autenticación.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfigurations {

    /**
     * Configura la cadena de filtros de seguridad.
     * Deshabilita CSRF, establece una política de sesión sin estado (Stateless),
     * define los permisos de acceso a las rutas y agrega el filtro de seguridad
     * personalizado.
     *
     * @param http Objeto HttpSecurity para configurar la seguridad web.
     * @return SecurityFilterChain configurada.
     * @throws Exception Si ocurre un error al configurar la seguridad.
     */

    @Autowired
    private SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(
                        req -> req.requestMatchers(HttpMethod.POST, "/login").permitAll()
                                .requestMatchers("/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**").permitAll()
                                .anyRequest()
                                .authenticated())
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Expone el AuthenticationManager como un Bean.
     * Es necesario para inyectarlo en los controladores que realizan autenticación
     * manual.
     *
     * @param configuration Objeto AuthenticationConfiguration proporcionado por
     *                      Spring Security.
     * @return El AuthenticationManager configurado.
     * @throws Exception Si falla la obtención del manager.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    /**
     * Define el encoder para las contraseñas.
     * Utiliza BCrypt para hashing seguro de contraseñas.
     *
     * @return Una instancia de BCryptPasswordEncoder.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
