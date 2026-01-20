package med.voll.krakendevcl.api.domain.consulta.validaciones.reserva;

import med.voll.krakendevcl.api.domain.consulta.DatosReservaConsulta;

/**
 * Interfaz para definir validadores de consultas médicas.
 * 
 * Sigue el principio SOLID de Responsabilidad Única y permite la extensión
 * de nuevas reglas de negocio sin modificar el código cliente.
 */
public interface ValidadorDeConsultas {

    /**
     * Ejecuta la validación específica de la regla de negocio.
     * 
     * @param datos Los datos de la reserva a validar.
     * @throws ValidationException Si la validación falla.
     */
    void validar(DatosReservaConsulta datos);
}
