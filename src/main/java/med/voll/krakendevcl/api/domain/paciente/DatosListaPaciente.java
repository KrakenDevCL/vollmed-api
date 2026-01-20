package med.voll.krakendevcl.api.domain.paciente;

/**
 * DTO para mostrar el listado de pacientes.
 * Proyecta solo la información esencial para las listas.
 */
public record DatosListaPaciente(Long id, String nombre, String email, String documentoIdentidad) {

    /**
     * Constructor para mapear desde la entidad Paciente.
     * 
     * @param paciente La entidad persistida.
     */
    public DatosListaPaciente(Paciente paciente) {
        this(paciente.getId(), paciente.getNombre(), paciente.getEmail(), paciente.getDocumento_identidad());
    }
}
