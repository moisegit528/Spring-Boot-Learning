package br.com.moises.lojavirtualapi.Handler;

import br.com.moises.lojavirtualapi.Dto.ErroResponseDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.Exception.ConflictException;
import br.com.moises.lojavirtualapi.Exception.NotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(BadRequestionException.class)
    public ResponseEntity<ErroResponseDto> handleBadRequestException(BadRequestionException ex) {
        ErroResponseDto responseBad = ErroResponseDto.builder()
                .message(ex.getMessage())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseBad);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErroResponseDto> handleNotFoundException(NotFoundException ex) {
        ErroResponseDto responseNotFound = ErroResponseDto.builder()
                .message(ex.getMessage())
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseNotFound);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<String> handleConflict(ConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleIntegrity(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Dado já cadastrado no sistema");
    }
}
