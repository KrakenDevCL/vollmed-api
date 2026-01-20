package med.voll.krakendevcl.api.domain.medico;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.krakendevcl.api.domain.direccion.Direccion;

/**
 * Entidad JPA que representa a un médico en la base de datos.
 * 
 * @Table: Especifica el nombre de la tabla en la base de datos ("medicos").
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
@Table(name = "medicos")
@Entity(name = "Medico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Medico {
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
     * Indica si el médico está activo en el sistema.
     * True: activo
     * False: eliminado lógicamente
     */
    private Boolean activo;
    private String nombre;
    private String email;
    private String telefono;
    private String documento;

    /**
     * @Enumerated: Especifica cómo se debe persistir un enum en la base de datos.
     *              EnumType.STRING guarda el nombre del enum como texto (ej.
     *              "ORTOPEDIA"),
     *              lo cual es más seguro que guardar el índice numérico (ORDINAL).
     */
    @Enumerated(EnumType.STRING)
    private Especialidad especialidad;

    /**
     * @Embedded: Indica que el campo 'direccion' no es una entidad separada, sino
     *            que sus atributos se mapearán a columnas en la misma tabla
     *            'medicos'.
     *            Esto permite organizar el código mejor sin crear tablas extra
     *            innecesarias.
     */
    @Embedded
    private Direccion direccion;

    public Medico(DatosRegistroMedico datos) {
        this.id = null;
        this.activo = true;
        this.nombre = datos.nombre();
        this.email = datos.email();
        this.telefono = datos.telefono();
        this.documento = datos.documento();
        this.especialidad = datos.especialidad();
        this.direccion = new Direccion(datos.direccion());
    }

    /**
     * Actualiza los datos del médico con la información proporcionada.
     * Solo actualiza los campos que no son nulos en el DTO.
     * 
     * @param datos Objeto con los nuevos datos del médico.
     */
    public void actualizarInformaciones(@Valid DatosActualizacionMedico datos) {
        if (datos.nombre() != null) {
            this.nombre = datos.nombre();
        }
        if (datos.telefono() != null) {
            this.telefono = datos.telefono();
        }
        if (datos.direccion() != null) {
            this.direccion.actualizarDireccion(datos.direccion());
        }
    }

    /**
     * Realiza una eliminación lógica del médico.
     * Establece el campo 'activo' a false.
     */
    public void eliminar() {
        this.activo = false;
    }

}
