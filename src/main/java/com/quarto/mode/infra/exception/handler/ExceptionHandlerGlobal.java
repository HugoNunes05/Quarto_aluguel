package com.quarto.mode.infra.exception.handler;

import com.quarto.mode.infra.exception.cliente.ClienteJaCadastradoException;
import com.quarto.mode.infra.exception.cliente.ClienteRecursoNaoEncontrado;
import com.quarto.mode.infra.exception.quarto.QuartoJaCadastradoException;
import com.quarto.mode.infra.exception.quarto.QuartoNaoEncontrado;
import com.quarto.mode.infra.exception.reserva.ReservaErroNaData;
import com.quarto.mode.infra.exception.reserva.ReservaIndisponivel;
import com.quarto.mode.infra.exception.reserva.ReservaNaoEncontrado;
import com.quarto.mode.infra.exception.reserva.ReservaPrecoDiariaNulo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class ExceptionHandlerGlobal {

    @ExceptionHandler(ClienteJaCadastradoException.class)
    public ResponseEntity<Map<String, Object>> handleClienteJaCadastrado(ClienteJaCadastradoException exception) {
        return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(ClienteRecursoNaoEncontrado.class)
    public ResponseEntity<Map<String, Object>> handleClienteNaoEncontrado(ClienteRecursoNaoEncontrado exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(QuartoJaCadastradoException.class)
    public ResponseEntity<Map<String, Object>> handleQuartoJaCadastrado(QuartoJaCadastradoException exception) {
        return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(QuartoNaoEncontrado.class)
    public ResponseEntity<Map<String, Object>> handleQuartoNaoEncontrado(QuartoNaoEncontrado exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(ReservaErroNaData.class)
    public ResponseEntity<Map<String, Object>> handleReservaErroData(ReservaErroNaData exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(ReservaIndisponivel.class)
    public ResponseEntity<Map<String, Object>> handleReservaIndisponivel(ReservaIndisponivel exception) {
        return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(ReservaNaoEncontrado.class)
    public ResponseEntity<Map<String, Object>> handleReservaNaoEncontrado(ReservaNaoEncontrado exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(ReservaPrecoDiariaNulo.class)
    public ResponseEntity<Map<String, Object>> handlePrecoNulo(ReservaPrecoDiariaNulo exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String menssage) {
        Map<String, Object> erroBody = new HashMap<>();
        erroBody.put("timestamp", LocalDateTime.now());
        erroBody.put("status", status.value());
        erroBody.put("error", status.getReasonPhrase());
        erroBody.put("message", menssage);

        return ResponseEntity.status(status).body(erroBody);
    }
}
