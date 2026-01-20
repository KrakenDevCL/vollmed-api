package med.voll.krakendevcl.api.controller;

import jakarta.validation.Valid;
import med.voll.krakendevcl.api.domain.paciente.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.UriComponentsBuilder;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

/**
 * Controlador REST para manejar las operaciones relacionadas con los pacientes.
 * 
 * @RestController: Indica que esta clase es un controlador donde cada método
 *                  devuelve un objeto de dominio.
 *                  @RequestMapping("pacientes"): Mapea las solicitudes HTTP que
 *                  llegan a la ruta
 *                  "/pacientes" a esta clase.
 *                  Requiere autenticación para todos los métodos.
 */
@RestController
@RequestMapping("pacientes")
@SecurityRequirement(name = "bearer-key")
public class PacienteController {

    /**
     * @Autowired: Inyección de dependencias del repositorio de pacientes.
     */
    @Autowired
    private PacienteRepository repository;

    /**
     * Registra un nuevo paciente en la base de datos.
     * 
     * @PostMapping: Mapea solicitudes POST.
     * @Transactional: Ejecuta el método dentro de una transacción.
     * @Valid: Valida los datos recibidos contra las anotaciones del DTO.
     * 
     * @param datos      Objeto con la información del nuevo paciente.
     * @param uriBuilder Utilidad para construir la URI del nuevo recurso.
     * @return ResponseEntity con código 201 Created y los detalles del paciente.
     */
    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroPaciente datos, UriComponentsBuilder uriBuilder) {
        var paciente = new Paciente(datos);
        repository.save(paciente);

        var uri = uriBuilder.path("/pacientes/{id}").buildAndExpand(paciente.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetallePaciente(paciente));
    }

    /**
     * Obtiene el listado de pacientes activos.
     * 
     * @GetMapping: Mapea solicitudes GET.
     * @PageableDefault: Configura los parámetros por defecto de la paginación.
     * 
     * @return Una página de DTOs con la información básica de los pacientes.
     */
    @GetMapping
    public ResponseEntity<Page<DatosListaPaciente>> listar(
            @PageableDefault(page = 0, size = 10, sort = { "nombre" }) Pageable paginacion) {
        var page = repository.findAllByActivoTrue(paginacion).map(DatosListaPaciente::new);
        return ResponseEntity.ok(page);
    }

    /**
     * Actualiza la información de un paciente existente.
     * 
     * @PutMapping: Mapea solicitudes PUT.
     * @Transactional: Garantiza la transacción para la actualización (Dirty
     *                 Checking).
     * 
     * @param datos DTO con la información a actualizar.
     * @return ResponseEntity con los detalles actualizados del paciente.
     */
    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody @Valid DatosActualizacionPaciente datos) {
        var paciente = repository.getReferenceById(datos.id());
        paciente.atualizarInformacion(datos);

        return ResponseEntity.ok(new DatosDetallePaciente(paciente));
    }

    /**
     * Elimina lógicamente un paciente (lo desactiva).
     * 
     * @DeleteMapping("/{id}"): Mapea solicitudes DELETE con un ID en la ruta.
     * 
     * @param id ID del paciente a eliminar.
     * @return ResponseEntity con código 204 No Content.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        var paciente = repository.getReferenceById(id);
        paciente.desactivar();

        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene los detalles de un paciente específico por su ID.
     * 
     * @GetMapping("/{id}"): Mapea solicitudes GET con un ID en la ruta.
     * 
     * @param id ID del paciente a consultar.
     * @return ResponseEntity con los detalles completos del paciente.
     */
    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var paciente = repository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetallePaciente(paciente));
    }
}
