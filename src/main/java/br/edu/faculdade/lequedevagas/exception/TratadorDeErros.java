package br.edu.faculdade.lequedevagas.exception;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class TratadorDeErros {
    @ExceptionHandler(PropertyReferenceException.class)
    public ProblemDetail ordenacao(PropertyReferenceException e) { return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Campo de ordenação inválido: " + e.getPropertyName()); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflito(DataIntegrityViolationException e) { return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "O dado conflita com um registro existente."); }
}
