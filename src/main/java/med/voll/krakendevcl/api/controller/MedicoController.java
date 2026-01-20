package med.voll.krakendevcl.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.krakendevcl.api.domain.medico.DatosActualizacionMedico;
import med.voll.krakendevcl.api.domain.medico.DatosDetalleMedico;
import med.voll.krakendevcl.api.domain.medico.DatosListaMedico;
import med.voll.krakendevcl.api.domain.medico.DatosRegistroMedico;
import med.voll.krakendevcl.api.domain.medico.Medico;
import med.voll.krakendevcl.api.domain.medico.MedicoRepository;

/**
 * Controlador REST para manejar las operaciones relacionadas con los médicos.
 * 
 * @RestController: Indica que esta clase es un controlador donde cada método
 *                  devuelve un objeto de dominio
 *                  en lugar de una vista. Simplifica la creación de servicios
 *                  web RESTful.
 *                  @RequestMapping("/medicos"): Mapea las solicitudes HTTP que
 *                  llegan a la ruta "/medicos" a esta clase.
 *                  Todos los endpoints están protegidos y requieren un token
 *                  Bearer válido.
 */
@RestController
@RequestMapping("/medicos")
@SecurityRequirement(name = "bearer-key")
public class MedicoController {

    /**
     * @Autowired: Inyección de dependencias. Spring instanciará automáticamente
     *             esta interfaz (repositorio)
     *             para que podamos usarla sin necesidad de inicializarla
     *             manualmente.
     */
    @Autowired
    private MedicoRepository repository;

    /**
     * Método para registrar un nuevo médico.
     * 
     * @PostMapping: Mapea las solicitudes HTTP POST a este método.
     *               Se usa comúnmente para crear nuevos recursos.
     * 
     * @Transactional: Asegura que el método se ejecute dentro de una transacción de
     *                 base de datos.
     *                 Si ocurre un error, se realiza un rollback automáticamente.
     *                 Es útil para escrituras.
     * 
     * @RequestBody: Indica que el parámetro del método debe ser vinculado al cuerpo
     *               de la solicitud web.
     *               Spring convierte automáticamente el JSON recibido en el objeto
     *               'DatosRegistroMedico'.
     * 
     * @Valid: Ejecuta la validación de Bean Validation sobre el objeto recibido.
     *         Si los datos no cumplen con las restricciones definidas en el DTO
     *         (como @NotBlank, @Email), Spring lanzará una excepción
     *         (MethodArgumentNotValidException)
     *         y devolverá un error 400 Bad Request por defecto.
     * 
     * @param datos                DTO con los datos del médico a registrar.
     * @param uriComponentsBuilder Utilidad para construir URIs dinámicas.
     *                             Se usa para generar la URL del recurso creado.
     * @return ResponseEntity con código 201 Created y la URI del nuevo recurso en
     *         el header 'Location',
     *         además de los detalles del médico en el cuerpo.
     */
    @Transactional
    @PostMapping
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroMedico datos,
            UriComponentsBuilder uriComponentsBuilder) {
        // Crea una nueva entidad Medico a partir de los datos recibidos (DTO) y la
        // guarda en la base de datos
        var medico = new Medico(datos);
        repository.save(medico);

        var uri = uriComponentsBuilder.path("/medicos/{id}").buildAndExpand(medico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleMedico(medico));
    }

    /**
     * Obtiene el listado de médicos activos.
     * 
     * @GetMapping: Mapea las solicitudes HTTP GET a este método.
     *              Se usa para recuperar datos del servidor.
     * 
     * @return Una lista de objetos DatosListaMedico que representan a los médicos.
     *         Se convierten las entidades Medico a DTOs para exponer solo los datos
     *         necesarios.
     */
    @GetMapping
    public ResponseEntity<Page<DatosListaMedico>> listar(
            @PageableDefault(size = 10, sort = { "nombre" }) Pageable paginacion) {
        // repository.findAll(paginacion): Recupera una página de entidades Medico de la
        // base de datos
        // .map(DatosListaMedico::new): Transforma cada entidad Medico recuperada en un
        // DTO DatosListaMedico
        var page = repository.findAllByActivoTrue(paginacion).map(DatosListaMedico::new);

        return ResponseEntity.ok(page);
    }

    /**
     * Actualiza la información de un médico existente.
     * 
     * @PutMapping: Mapea las solicitudes HTTP PUT a este método.
     *              Se usa para actualizar recursos completos o parciales.
     * 
     * @Transactional: Garantiza la integridad de los datos durante la
     *                 actualización.
     *                 Al finalizar el método, JPA detecta los cambios en la entidad
     *                 (Dirty Checking) y realiza el update en la base de datos
     *                 automáticamente.
     * 
     * @param datos DTO con la información a actualizar.
     * @return ResponseEntity con los detalles actualizados del médico.
     */
    @Transactional
    @PutMapping
    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizacionMedico datos) {
        var medico = repository.getReferenceById(datos.id());
        medico.actualizarInformaciones(datos);

        return ResponseEntity.ok(new DatosDetalleMedico(medico));
    }

    /**
     * Elimina lógicamente un médico de la base de datos (lo desactiva).
     * 
     * @DeleteMapping: Mapea las solicitudes HTTP DELETE a este método.
     * @Transactional: Abre una transacción para realizar la operación de escritura.
     * @param id ID del médico a eliminar.
     * @return ResponseEntity con código 204 No Content.
     */
    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        var medico = repository.getReferenceById(id);
        medico.eliminar();

        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene los detalles de un médico por su ID.
     * 
     * @GetMapping("/{id}"): Mapea las solicitudes HTTP GET a la ruta /medicos/{id}.
     * 
     * @param id ID del médico a consultar.
     * @return ResponseEntity con los detalles del médico.
     */
    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var medico = repository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetalleMedico(medico));
    }
}
