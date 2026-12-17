package br.com.moises.lojavirtualapi.Service;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import br.com.moises.lojavirtualapi.database.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public void novoCliente(ClienteDto clienteDto) throws BadRequestionException {
       ClienteEntity cliente = clienteRepository.findByEmail(clienteDto.getEmail());
       if(cliente != null){
           throw new BadRequestionException ("Email já cadastrado no sistema");
       }
       cliente = ClienteEntity.builder()
               .nome(clienteDto.getNome())
               .email(clienteDto.getEmail())
               .build();

       clienteRepository.save(cliente);
    }

    public List<ClienteDto> listarCliente() {
        return clienteRepository.findAll().stream()
                .map(cliente -> ClienteDto.builder()
                        .nome(cliente.getNome())
                        .build())
                .toList();

    }

    @Transactional
    public void deleteCliente(String email) throws BadRequestionException {
        ClienteEntity cliente = clienteRepository.deleteByEmail(email)
                .orElseThrow(() -> new BadRequestionException("Email não encontrado"));
        clienteRepository.delete(cliente);
    }
}
