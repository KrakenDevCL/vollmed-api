package med.voll.krakendevcl.api.domain.consulta;

import jakarta.validation.constraints.NotNull;

/**
 * DTO que contiene la información necesaria para cancelar una consulta.
 * 
 * @param idConsulta El ID de la consulta a cancelar.
 * @param motivo     El motivo por el cual se cancela la consulta.
 */
public record DatosCancelamientoConsulta(
        @NotNull Long idConsulta,

        @NotNull MotivoCancelamiento motivo) {
}
