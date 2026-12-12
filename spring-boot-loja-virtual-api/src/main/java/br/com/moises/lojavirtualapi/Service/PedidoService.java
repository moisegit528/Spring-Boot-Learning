package br.com.moises.lojavirtualapi.Service;

import br.com.moises.lojavirtualapi.database.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;

}
