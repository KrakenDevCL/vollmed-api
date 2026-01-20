package med.voll.krakendevcl.api.domain;

public class ValidationException extends RuntimeException {
    
    public ValidationException(String mensaje){
        super(mensaje);
    }
    
}
