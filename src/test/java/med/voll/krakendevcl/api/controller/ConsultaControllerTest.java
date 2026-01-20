package med.voll.krakendevcl.api.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import med.voll.krakendevcl.api.domain.consulta.DatosDetalleConsulta;
import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;
import med.voll.krakendevcl.api.domain.consulta.ReservaDeConsultas;
import med.voll.krakendevcl.api.domain.medico.Especialidad;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.time.LocalDateTime;

/**
 * Clase de pruebas de integración para el controlador de consultas.
 * Verifica el comportamiento de los endpoints relacionados con la reserva de
 * consultas.
 */
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureJsonTesters
public class ConsultaControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JacksonTester<DatosReservaConsulta> datosReservaConsultaJson;

    @Autowired
    private JacksonTester<DatosDetalleConsulta> datosDetalleConsultaJson;

    @MockBean
    private ReservaDeConsultas reservaDeConsultas;

    /**
     * Escenario de prueba para validar la respuesta del servidor cuando se intenta
     * reservar una consulta
     * sin proporcionar los datos necesarios en el cuerpo de la solicitud (body
     * vacío).
     * Se espera recibir un código de estado HTTP 400 (Bad Request).
     *
     * @throws Exception si ocurre algún error durante la ejecución de la petición
     *                   mock.
     */
    @Test
    @DisplayName("Deberia devolver http 400 cuando la request no tenga datos")
    @WithMockUser
    void reservar_escenario1() throws Exception {

        var response = mvc.perform(post("/consultas")).andReturn().getResponse();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST.value());

    }

    /**
     * Escenario de prueba para validar que se devuelve un código HTTP 200 y el JSON
     * esperado
     * cuando la solicitud contiene datos válidos.
     * <p>
     * Se verifica que la respuesta del controlador coincida con el DTO de detalle
     * de consulta.
     * Se utiliza comparación de contenido JSON para asegurar la integridad de los
     * datos.
     * </p>
     * 
     * @throws Exception en caso de errores en la ejecución de MockMvc
     */
    @Test
    @DisplayName("Deberia devolver http 200 cuando la request reciba un JSON valido")
    @WithMockUser
    void reservar_escenario2() throws Exception {

        var fecha = LocalDateTime.now().plusHours(1);
        var especialidad = Especialidad.CARDIOLOGIA;
        var datosDetalle = new DatosDetalleConsulta(null, 2l, 5l, fecha);

        when(reservaDeConsultas.reservar(any())).thenReturn(datosDetalle);

        var response = mvc.perform(post("/consultas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(datosReservaConsultaJson.write(new DatosReservaConsulta(2l, 5l, fecha, especialidad))
                        .getJson()))
                .andReturn().getResponse();

        var jsonEsperado = datosDetalleConsultaJson.write(datosDetalle).getJson();

        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK.value());
        assertThat(response.getContentAsString()).isEqualTo(jsonEsperado);

    }
}
