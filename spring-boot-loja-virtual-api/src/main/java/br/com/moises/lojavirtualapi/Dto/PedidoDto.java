package br.com.moises.lojavirtualapi.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PedidoDto {

    @NotBlank
    private Integer numeroPedido;
    @NotBlank
    private BigDecimal statusPedido;
}
