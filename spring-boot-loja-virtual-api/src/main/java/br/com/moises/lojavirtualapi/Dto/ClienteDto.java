package br.com.moises.lojavirtualapi.Dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ClienteDto {

    @NotNull
    private Integer cpf;
    @NotBlank
    private String nome;
    @NotBlank
    private String email;
}
