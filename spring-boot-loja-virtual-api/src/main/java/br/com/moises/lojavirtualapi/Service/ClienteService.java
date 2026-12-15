package br.com.moises.lojavirtualapi.Service;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import br.com.moises.lojavirtualapi.database.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    void deleteCliente(ClienteDto clienteDto) throws BadRequestionException {
        ClienteEntity cliente = clienteRepository.findByEmail(clienteDto.getEmail());
        if(cliente ){
            throw new BadRequestionException("Email não encontrado no sistema");
        }
    }
}
