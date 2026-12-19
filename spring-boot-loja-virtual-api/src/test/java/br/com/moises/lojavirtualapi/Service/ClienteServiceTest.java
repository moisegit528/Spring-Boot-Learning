package br.com.moises.lojavirtualapi.Service;

import br.com.moises.lojavirtualapi.Dto.ClienteDto;
import br.com.moises.lojavirtualapi.Exception.BadRequestionException;
import br.com.moises.lojavirtualapi.Exception.NotFoundException;
import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import br.com.moises.lojavirtualapi.database.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void novoClienteQuandoEmailECpfSaoIneditosDeveSalvarCliente() {
        ClienteDto clienteDto = ClienteDto.builder()
                .cpf("12345678900")
                .nome("Ana")
                .email("ana@example.com")
                .build();
        when(clienteRepository.existsByEmail(clienteDto.getEmail())).thenReturn(false);
        when(clienteRepository.existsByCpf(clienteDto.getCpf())).thenReturn(false);

        clienteService.novoCliente(clienteDto);

        ArgumentCaptor<ClienteEntity> clienteCaptor = ArgumentCaptor.forClass(ClienteEntity.class);
        verify(clienteRepository).save(clienteCaptor.capture());
        ClienteEntity clienteSalvo = clienteCaptor.getValue();
        assertEquals(clienteDto.getCpf(), clienteSalvo.getCpf());
        assertEquals(clienteDto.getNome(), clienteSalvo.getNome());
        assertEquals(clienteDto.getEmail(), clienteSalvo.getEmail());
    }

    @Test
    void novoClienteQuandoEmailJaExisteDeveLancarExcecaoSemVerificarCpfOuSalvar() {
        ClienteDto clienteDto = ClienteDto.builder()
                .cpf("12345678900")
                .nome("Ana")
                .email("ana@example.com")
                .build();
        when(clienteRepository.existsByEmail(clienteDto.getEmail())).thenReturn(true);

        assertThrows(BadRequestionException.class, () -> clienteService.novoCliente(clienteDto));

        verify(clienteRepository, never()).existsByCpf(clienteDto.getCpf());
        verify(clienteRepository, never()).save(any(ClienteEntity.class));
    }

    @Test
    void novoClienteQuandoCpfJaExisteDeveLancarExcecaoSemSalvar() {
        ClienteDto clienteDto = ClienteDto.builder()
                .cpf("12345678900")
                .nome("Ana")
                .email("ana@example.com")
                .build();
        when(clienteRepository.existsByEmail(clienteDto.getEmail())).thenReturn(false);
        when(clienteRepository.existsByCpf(clienteDto.getCpf())).thenReturn(true);

        assertThrows(BadRequestionException.class, () -> clienteService.novoCliente(clienteDto));

        verify(clienteRepository, never()).save(any(ClienteEntity.class));
    }

    @Test
    void listarClienteDeveRetornarDtosComNomeEDeixarCpfEEmailNulos() {
        when(clienteRepository.findAll()).thenReturn(List.of(
                ClienteEntity.builder().nome("Ana").cpf("12345678900").email("ana@example.com").build(),
                ClienteEntity.builder().nome("Bia").cpf("98765432100").email("bia@example.com").build()
        ));

        List<ClienteDto> resultado = clienteService.listarCliente();

        assertEquals(2, resultado.size());
        assertEquals("Ana", resultado.get(0).getNome());
        assertNull(resultado.get(0).getCpf());
        assertNull(resultado.get(0).getEmail());
        assertEquals("Bia", resultado.get(1).getNome());
        assertNull(resultado.get(1).getCpf());
        assertNull(resultado.get(1).getEmail());
    }

    @Test
    void listarClienteQuandoRepositorioNaoTemClientesDeveRetornarListaVazia() {
        when(clienteRepository.findAll()).thenReturn(List.of());

        List<ClienteDto> resultado = clienteService.listarCliente();

        assertEquals(List.of(), resultado);
    }

    @Test
    void findByCpfQuandoClienteExisteDeveRetornarDtoComNomeECpf() {
        ClienteEntity cliente = ClienteEntity.builder()
                .cpf("12345678900")
                .nome("Ana")
                .email("ana@example.com")
                .build();
        when(clienteRepository.findByCpf(cliente.getCpf())).thenReturn(Optional.of(cliente));

        ClienteDto resultado = clienteService.findByCpf(cliente.getCpf());

        assertEquals(cliente.getNome(), resultado.getNome());
        assertEquals(cliente.getCpf(), resultado.getCpf());
        assertNull(resultado.getEmail());
    }

    @Test
    void findByCpfQuandoClienteNaoExisteDeveLancarNotFoundException() {
        when(clienteRepository.findByCpf("12345678900")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> clienteService.findByCpf("12345678900"));
    }

    @Test
    void deleteClienteQuandoEmailExisteDeveExcluirClienteEncontrado() {
        ClienteEntity cliente = ClienteEntity.builder()
                .cpf("12345678900")
                .nome("Ana")
                .email("ana@example.com")
                .build();
        when(clienteRepository.deleteByEmail(cliente.getEmail())).thenReturn(Optional.of(cliente));

        clienteService.deleteCliente(cliente.getEmail());

        verify(clienteRepository).deleteByEmail(cliente.getEmail());
        verify(clienteRepository).delete(cliente);
    }

    @Test
    void deleteClienteQuandoEmailNaoExisteDeveLancarNotFoundExceptionSemExcluirNovamente() {
        when(clienteRepository.deleteByEmail("ana@example.com")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> clienteService.deleteCliente("ana@example.com"));

        verify(clienteRepository).deleteByEmail("ana@example.com");
        verify(clienteRepository, never()).delete(any(ClienteEntity.class));
    }
}
