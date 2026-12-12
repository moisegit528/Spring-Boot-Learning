package br.com.moises.lojavirtualapi.Controller;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.Service.ClienteService;
import br.com.moises.spring_boot_jpa.exception.BadRequestException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void novoCliente(@Valid @RequestBody ClienteDto clienteDto) throws BadRequestionException {
        clienteService.novoCliente(clienteDto);
    }
}
