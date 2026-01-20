package med.voll.krakendevcl.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.krakendevcl.api.domain.consulta.DatosCancelamientoConsulta;
import med.voll.krakendevcl.api.domain.consulta.DatosDetalleConsulta;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;
import med.voll.krakendevcl.api.domain.consulta.ReservaDeConsultas;
import org.springframework.web.bind.annotation.DeleteMapping;

/**
 * Controlador REST para el manejo de operaciones relacionadas con las consultas
 * médicas.
 * <p>
 * Esta clase expone endpoints para agendar, cancelar y consultar detalles de
 * las citas médicas.
 * Utiliza las anotaciones de Spring Web para mapear las solicitudes HTTP.
 * Requiere autenticación mediante Token JWT (@SecurityRequirement(name =
 * "bearer-key")).
 * </p>
 */
@RestController
@RequestMapping("consultas")
@SecurityRequirement(name = "bearer-key")
public class ConsultaController {
    /**
     * Agenda una nueva consulta médica en la base de datos.
     * <p>
     * Este método recibe los datos necesarios para la reserva (médico, paciente,
     * fecha),
     * valida la información y, si es correcta, persiste la consulta.
     * Retorna los detalles de la consulta recién creada.
     * </p>
     *
     * @param datos Objeto {@link DatosReservaConsulta} que contiene la información
     *              de la reserva
     *              (id del médico, id del paciente, fecha y hora). Se valida
     *              automáticamente con {@code @Valid}.
     * @return {@link ResponseEntity} con el objeto {@link DatosDetalleConsulta} que
     *         contiene
     *         la información de la consulta agendada y el código HTTP 200 (OK).
     */
    @Autowired
    private ReservaDeConsultas reserva;

    @PostMapping
    @Transactional
    public ResponseEntity reservar(@RequestBody @Valid DatosReservaConsulta datos) {

        var detalleConsulta = reserva.reservar(datos);

        return ResponseEntity.ok(detalleConsulta);
    }

    @DeleteMapping
    @Transactional
    public ResponseEntity cancelar(@RequestBody @Valid DatosCancelamientoConsulta datos) {
        reserva.cancelar(datos);
        return ResponseEntity.noContent().build();
    }
}
