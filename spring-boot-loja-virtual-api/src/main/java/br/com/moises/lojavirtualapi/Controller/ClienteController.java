package br.com.moises.lojavirtualapi.Controller;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.Service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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


    @GetMapping("/list")
    @ResponseStatus(HttpStatus.ACCEPTED)
    List<ClienteDto> listarCliente() {
        return clienteService.listarCliente();
    }

    @GetMapping("/{cpf}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    ClienteDto findByCpf(@PathVariable String cpf) {
       return clienteService.findByCpf(cpf);
    }

    @DeleteMapping("/delete/{email}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    void deleteCliente(@PathVariable String email) throws BadRequestionException {
        clienteService.deleteCliente(email);
    }
}
