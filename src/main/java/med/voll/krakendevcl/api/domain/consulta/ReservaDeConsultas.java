package med.voll.krakendevcl.api.domain.consulta;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.validaciones.cancelamiento.ValidadorCancelamientoDeConsulta;
import med.voll.krakendevcl.api.domain.consulta.validaciones.reserva.ValidadorDeConsultas;
import med.voll.krakendevcl.api.domain.medico.Medico;
import med.voll.krakendevcl.api.domain.medico.MedicoRepository;
import med.voll.krakendevcl.api.domain.paciente.PacienteRepository;

@Service
/**
 * Servicio de dominio responsable de la lógica de negocio para la reserva de
 * consultas médicas.
 * <p>
 * Se encarga de validar las reglas de negocio, seleccionar el médico adecuado
 * (específico o aleatorio)
 * y persistir la nueva consulta en la base de datos.
 * </p>
 * <p>
 * Utiliza un patrón de diseño Strategy para ejecutar dinámicamente una lista de
 * validadores {@link ValidadorDeConsultas} inyectados por Spring.
 * </p>
 */
public class ReservaDeConsultas {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private List<ValidadorDeConsultas> validadores;

    @Autowired
    private List<ValidadorCancelamientoDeConsulta> validadoresCancelamiento;

    /**
     * Realiza el proceso de reserva de una consulta médica.
     * <p>
     * Valida la existencia del paciente y del médico (si fue especificado).
     * Ejecuta todas las reglas de negocio definidas en los validadores
     * implementados.
     * Si no se especifica un médico, selecciona uno aleatorio disponible según la
     * especialidad.
     * Finalmente, crea y guarda la entidad {@link Consulta}.
     * </p>
     *
     * @param datos Objeto {@link DatosReservaConsulta} con la información necesaria
     *              para agendar la cita.
     * @throws ValidationException Si el paciente o el médico informado no existen,
     *                             si falla alguna validación de negocio,
     *                             o si faltan datos requeridos.
     */
    public DatosDetalleConsulta reservar(DatosReservaConsulta datos) {

        if (!pacienteRepository.existsById(datos.idPaciente())) {
            throw new ValidationException("No existe un paciente con el id informado");
        }

        if (datos.idMedico() != null && !medicoRepository.existsById(datos.idMedico())) {
            throw new ValidationException("No existe un médico con el id informado");
        }

        // Validadores
        validadores.forEach(v -> v.validar(datos));

        var medico = elegirMedico(datos);
        if (medico == null) {
            throw new ValidationException("No existe un médico disponible en ese horario");
        }
        var paciente = pacienteRepository.findById(datos.idPaciente()).get();

        var consulta = new Consulta(null, medico, paciente, datos.fecha(), null);

        consultaRepository.save(consulta);
        return new DatosDetalleConsulta(consulta);
    }

    /**
     * Determina el médico que atenderá la consulta.
     * <p>
     * Si se proporciona un ID de médico en los datos, se recupera dicho médico.
     * Si no, se hace uso del repositorio para encontrar un médico aleatorio
     * disponible
     * para la fecha y especialidad solicitada.
     * </p>
     *
     * @param datos Datos de la reserva que incluyen opcionalmente el ID del médico
     *              o la especialidad requerida.
     * @return La entidad {@link Medico} asignada para la consulta.
     * @throws ValidationException Si no se selecciona médico ni especialidad.
     */
    private Medico elegirMedico(DatosReservaConsulta datos) {
        if (datos.idMedico() != null) {
            return medicoRepository.getReferenceById(datos.idMedico());
        }

        if (datos.especialidad() == null) {
            throw new ValidationException("Es necesario elegir una especialidad cuando no se selecciona un médico");
        }

        return medicoRepository.elegirMedicoAleatorioDisponibleEnLaFecha(datos.especialidad(), datos.fecha());
    }

    public void cancelar(DatosCancelamientoConsulta datos) {
        if (!consultaRepository.existsById(datos.idConsulta())) {
            throw new ValidationException("¡El Id informado de la consulta no existe!");
        }

        validadoresCancelamiento.forEach(v -> v.validar(datos));

        var consulta = consultaRepository.getReferenceById(datos.idConsulta());
        consulta.cancelar(datos.motivo());
    }
}
