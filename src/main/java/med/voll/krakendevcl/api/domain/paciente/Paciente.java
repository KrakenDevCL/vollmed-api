package med.voll.krakendevcl.api.domain.paciente;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import med.voll.krakendevcl.api.domain.direccion.Direccion;

/**
 * Entidad JPA que representa a un paciente en la base de datos.
 * 
 * @Table: Especifica el nombre de la tabla en la base de datos ("pacientes").
 * @Entity: Indica que esta clase es una entidad JPA y está mapeada a una tabla
 *          de base de datos.
 * @Getter: Anotación de Lombok para generar automáticamente los getters de
 *          todos los campos.
 * @NoArgsConstructor: Anotación de Lombok para generar un constructor sin
 *                     argumentos (requerido por JPA).
 * @AllArgsConstructor: Anotación de Lombok para generar un constructor con
 *                      todos los argumentos.
 * @EqualsAndHashCode(of = "id"): Lombok genera equals y hashcode usando solo el
 *                       campo "id".
 */
@Getter
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Paciente")
@Table(name = "pacientes")
public class Paciente {

    /**
     * @Id: Marca este campo como la clave primaria de la entidad.
     * @GeneratedValue: Define la estrategia de generación de la clave primaria.
     *                  IDENTITY indica que la base de datos se encarga de
     *                  autoincrementar el ID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Indica si el paciente está activo en el sistema.
     * True: activo
     * False: eliminado lógicamente
     */
    private Boolean activo;
    private String nombre;
    private String email;
    private String documento_identidad;
    private String telefono;

    /**
     * @Embedded: Indica que el campo 'direccion' no es una entidad separada, sino
     *            que sus atributos se mapearán a columnas en la misma tabla
     *            'pacientes'.
     */
    @Embedded
    private Direccion direccion;

    public Paciente(DatosRegistroPaciente datos) {
        this.activo = true;
        this.nombre = datos.nombre();
        this.email = datos.email();
        this.telefono = datos.telefono();
        this.documento_identidad = datos.documento_identidad();
        this.direccion = new Direccion(datos.direccion());
    }

    /**
     * Actualiza los datos del paciente con la información proporcionada.
     * Solo actualiza los campos que no son nulos en el DTO.
     * 
     * @param datos Objeto con los nuevos datos del paciente.
     */
    public void atualizarInformacion(DatosActualizacionPaciente datos) {
        if (datos.nombre() != null) {
            this.nombre = datos.nombre();
        }

        if (datos.telefono() != null)
            this.telefono = datos.telefono();

        if (datos.direccion() != null)
            direccion.actualizarDireccion(datos.direccion());
    }

    /**
     * Realiza una eliminación lógica del paciente.
     * Establece el campo 'activo' a false.
     */
    public void desactivar() {
        this.activo = false;
    }
}
