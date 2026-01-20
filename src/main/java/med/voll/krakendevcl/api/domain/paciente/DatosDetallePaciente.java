package med.voll.krakendevcl.api.domain.paciente;

import med.voll.krakendevcl.api.domain.direccion.Direccion;

/**
 * DTO para devolver los detalles completos de un paciente.
 * Se usa tras registrar, actualizar o consultar un paciente específico.
 */
public record DatosDetallePaciente(String nombre, String email, String telefono, String documentoIdentidad,
        Direccion direccion) {

    /**
     * Mapea los datos desde la entidad Paciente.
     * 
     * @param paciente Entidad fuente con los datos persistidos.
     */
    public DatosDetallePaciente(Paciente paciente) {
        this(paciente.getNombre(), paciente.getEmail(), paciente.getTelefono(), paciente.getDocumento_identidad(),
                paciente.getDireccion());
    }
}
