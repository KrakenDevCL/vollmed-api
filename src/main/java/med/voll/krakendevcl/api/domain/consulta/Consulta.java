package med.voll.krakendevcl.api.domain.consulta;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.krakendevcl.api.domain.medico.Medico;
import med.voll.krakendevcl.api.domain.paciente.Paciente;

@Table(name = "consultas")
@Entity(name = "Consulta")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
/**
 * Entidad JPA que representa una consulta médica en la base de datos.
 * <p>
 * Esta clase mapea la tabla "consultas" y contiene la información fundamental
 * de las citas programadas, estableciendo la relación entre un {@link Medico}
 * y un {@link Paciente} para una fecha y hora específicas.
 * </p>
 */
public class Consulta {

    /**
     * Identificador único de la consulta (Primary Key).
     * Su valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * El médico asignado para atender esta consulta.
     * <p>
     * Se configura como una relación {@code ManyToOne} con carga perezosa (LAZY)
     * para optimizar el rendimiento, trayendo los datos del médico solo cuando sean
     * necesarios.
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id")
    private Medico medico;

    /**
     * El paciente que asistirá a la consulta.
     * <p>
     * Relación {@code ManyToOne} con carga perezosa (LAZY).
     * Vincula la consulta con el registro del paciente correspondiente.
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    /**
     * Fecha y hora exacta programada para la realización de la consulta.
     */
    private LocalDateTime fecha;

    /**
     * Motivo por el cual la consulta fue cancelada, si aplica.
     */
    @Column(name = "motivo_cancelamiento")
    @Enumerated(EnumType.STRING)
    private MotivoCancelamiento motivoCancelamiento;

    /**
     * Marca la consulta como cancelada asignando el motivo recibido.
     * 
     * @param motivo El motivo de la cancelación.
     */
    public void cancelar(MotivoCancelamiento motivo) {
        this.motivoCancelamiento = motivo;
    }
}
