package med.voll.krakendevcl.api.domain.paciente;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Interface Repository para la entidad Paciente.
 * Extiende de JpaRepository para heredar operaciones CRUD estándar.
 */
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    /**
     * Busca todos los pacientes activos en la base de datos con soporte de
     * paginación.
     * 
     * @param paginacion Objeto Pageable con la información de paginación y
     *                   búsqueda.
     * @return Una página de objetos Paciente donde el campo 'activo' es true.
     */
    Page<Paciente> findAllByActivoTrue(Pageable paginacion);

    @Query("""
            SELECT p.activo FROM Paciente p
            WHERE p.id = :idPaciente
            """)
    boolean findActivoById(Long idPaciente);
}
