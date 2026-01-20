package med.voll.krakendevcl.api.domain.medico;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repositorio para la gestión de datos de la entidad {@link Medico}.
 * <p>
 * Extiende de {@link JpaRepository} para proporcionar operaciones CRUD estándar
 * y paginación sobre la tabla de médicos en la base de datos.
 * </p>
 */
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    /**
     * Recupera un listado paginado de médicos que se encuentran activos.
     * 
     * @param paginacion Objeto {@link Pageable} que define los parámetros de
     *                   paginación (página, tamaño, orden).
     * @return Una {@link Page} que contiene los médicos activos encontrados.
     */
    Page<Medico> findAllByActivoTrue(Pageable paginacion);

    /**
     * Selecciona un médico de forma aleatoria que cumpla con los criterios de
     * disponibilidad.
     * <p>
     * Se utiliza una consulta nativa (SQL) para realizar esta operación de manera
     * eficiente en la base de datos.
     * Criterios:
     * <ul>
     * <li><b>Activo:</b> El médico debe estar marcado como activo en el sistema
     * (activo = 1).</li>
     * <li><b>Especialidad:</b> Debe coincidir con la especialidad solicitada. Se
     * usa SpEL para obtener el nombre del enum.</li>
     * <li><b>Disponibilidad:</b> No debe tener ninguna consulta agendada que
     * coincida exactamente con la fecha y hora proporcionadas.</li>
     * </ul>
     * </p>
     * 
     * @param especialidad La especialidad médica requerida.
     * @param fecha        La fecha y hora para la cual se busca disponibilidad.
     * @return Un objeto {@link Medico} disponible seleccionado aleatoriamente, o
     *         null si no hay ninguno.
     */
    @Query(value = """
            SELECT * FROM medicos m
            WHERE m.activo = 1
            AND m.especialidad = :#{#especialidad.name()}
            AND m.id NOT IN (
                SELECT c.medico_id FROM consultas c
                WHERE c.fecha = :fecha
            )
            ORDER BY RAND()
            LIMIT 1
            """, nativeQuery = true)
    Medico elegirMedicoAleatorioDisponibleEnLaFecha(Especialidad especialidad,
            LocalDateTime fecha);

    @Query("""
            SELECT m.activo FROM Medico m
            WHERE m.id = :idMedico
            """)
    boolean findActivoById(Long idMedico);
}
