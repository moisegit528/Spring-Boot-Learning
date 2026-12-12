package br.com.moises.lojavirtualapi.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProdutoDto {

    @NotBlank
    private String nome;
    @NotBlank
    private String categoria;
    @NotNull
    private BigDecimal preco;
}
