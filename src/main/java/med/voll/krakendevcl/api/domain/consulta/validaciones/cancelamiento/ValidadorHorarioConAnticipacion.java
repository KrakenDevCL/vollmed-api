package med.voll.krakendevcl.api.domain.consulta.validaciones.cancelamiento;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import med.voll.krakendevcl.api.domain.ValidationException;
import med.voll.krakendevcl.api.domain.consulta.ConsultaRepository;
import med.voll.krakendevcl.api.domain.consulta.DatosCancelamientoConsulta;

@Component
public class ValidadorHorarioConAnticipacion implements ValidadorCancelamientoDeConsulta {
    @Autowired
    private ConsultaRepository repository;

    @Override
    public void validar(DatosCancelamientoConsulta datos) {
        var consulta = repository.getReferenceById(datos.idConsulta());
        var ahora = LocalDateTime.now();
        var diferenciaEnHoras = Duration.between(ahora, consulta.getFecha()).toHours();

        if (diferenciaEnHoras < 24) {
            throw new ValidationException("¡La consulta solo puede ser cancelada con anticipación mínima de 24 horas!");
        }
    }
}
