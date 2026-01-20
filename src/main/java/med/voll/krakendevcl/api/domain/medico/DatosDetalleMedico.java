package med.voll.krakendevcl.api.domain.medico;

import med.voll.krakendevcl.api.domain.direccion.Direccion;

/**
 * Record (DTO) que encapsula los datos detallados de un médico.
 * Se utiliza para devolver la información completa de un médico en las
 * respuestas de la API,
 * específicamente después de operaciones de actualización o consulta detallada.
 */
public record DatosDetalleMedico(
        Long id,
        String nombre,
        String email,
        String documento,
        Especialidad especialidad,
        String telefono,
        Direccion direccion) {

    /**
     * Constructor que permite crear un objeto DatosDetalleMedico a partir de una
     * entidad Medico.
     * Facilita la conversión de la entidad JPA al DTO de respuesta.
     * 
     * @param medico Entidad Medico de la cual se extraerán los datos.
     */
    public DatosDetalleMedico(Medico medico) {
        this(medico.getId(),
                medico.getNombre(),
                medico.getEmail(),
                medico.getDocumento(),
                medico.getEspecialidad(),
                medico.getTelefono(),
                medico.getDireccion());
    }
}
