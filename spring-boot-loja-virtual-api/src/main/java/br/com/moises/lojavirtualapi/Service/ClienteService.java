package br.com.moises.lojavirtualapi.Service;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.Exception.NotFoundException;
import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import br.com.moises.lojavirtualapi.database.repository.ClienteRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public void novoCliente(ClienteDto clienteDto) throws BadRequestionException {
       if(clienteRepository.existsByEmail(clienteDto.getEmail())) {
           throw new BadRequestionException ("Email já cadastrado no sistema");
       }
       if(clienteRepository.existsByCpf(clienteDto.getCpf())) {
           throw new BadRequestionException("CPF consta como cadastrado no sistema");
       }
       ClienteEntity cliente = ClienteEntity.builder()
               .cpf(clienteDto.getCpf())
               .nome(clienteDto.getNome())
               .email(clienteDto.getEmail())
               .build();

       clienteRepository.save(cliente);
    }

    @Transactional(readOnly = true)
    public List<ClienteDto> listarCliente() {
        return clienteRepository.findAll().stream()
                .map(cliente -> ClienteDto.builder()
                        .nome(cliente.getNome())
                        .build())
                .toList();

    }

    @Transactional(readOnly = true)
    public ClienteDto findByCpf(String cpf) {
        ClienteEntity cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new NotFoundException("CPF não localizado no sistema."));

        return ClienteDto.builder()
                .nome(cliente.getNome())
                .cpf(cliente.getCpf())
                .build();
    }

    @Transactional
    public void deleteCliente(String email) throws NotFoundException {
        ClienteEntity cliente = clienteRepository.deleteByEmail(email)
                .orElseThrow(() -> new NotFoundException("Email não encontrado"));
        clienteRepository.delete(cliente);
    }
}
