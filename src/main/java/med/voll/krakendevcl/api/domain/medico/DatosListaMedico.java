package med.voll.krakendevcl.api.domain.medico;

/**
 * DTO (Data Transfer Object) para el listado de médicos.
 * 
 * Se utiliza para proyectar solo los datos relevantes que se mostrarán en la
 * lista,
 * evitando exponer todos los campos de la entidad Medico.
 * 
 * @param nombre       Nombre del médico.
 * @param email        Correo electrónico del médico.
 * @param documento    Documento de identidad del médico.
 * @param especialidad Especialidad médica.
 */
public record DatosListaMedico(
                Long id,
                String nombre,
                String email,
                String documento,
                Especialidad especialidad) {

        /**
         * Constructor que acepta una entidad Medico y la mapea a este DTO.
         * 
         * @param medico La entidad Medico de la cual extraer los datos.
         */
        public DatosListaMedico(Medico medico) {
                // Llama al constructor principal del record, extrayendo los datos necesarios de
                // la entidad Medico
                this(medico.getId(), medico.getNombre(), medico.getEmail(), medico.getDocumento(),
                                medico.getEspecialidad());
        }
}