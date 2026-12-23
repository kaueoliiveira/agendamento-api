package com.agendamento.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;
import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarErroValidacao(MethodArgumentNotValidException exception){
        var erros = exception.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(erro -> erro.getField(),erro -> erro.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);

    }
    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<String> tratarErroEmailJaCadastrado(EmailJaCadastradoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
    @ExceptionHandler(CpfJaCadastradoException.class)
    public ResponseEntity<String> tratarErroCpfJaCadastrado(CpfJaCadastradoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
    @ExceptionHandler(ProfissionalNaoEncontradoException.class)
    public ResponseEntity<String> tratarErroProfissionalNaoEncontrado(ProfissionalNaoEncontradoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erros);
    }
    @ExceptionHandler(HorarioInvalidoException.class)
    public ResponseEntity<String> tratarErroHorarioInvalidoException(HorarioInvalidoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> tratarJsonInvalido(HttpMessageNotReadableException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("JSON inválido ou campo com valor incorreto");
    }
    @ExceptionHandler(ServicoNaoEncontradoException.class)
    public ResponseEntity<String> tratarServicoNaoEncontrado(ServicoNaoEncontradoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erros);
    }
    @ExceptionHandler(ConflitoHorarioException.class)
    public ResponseEntity<String> tratarConflitoHorario(ConflitoHorarioException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erros);
    }
    @ExceptionHandler(ClienteNaoEncontradoException.class)
    public ResponseEntity<String> tratarClienteNaoEncontrado(ClienteNaoEncontradoException exception){
        var erros = exception.getMessage();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erros);
    }
}

