package br.com.moises.lojavirtualapi.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ClienteDto {

    @NotBlank
    private String nome;
    @NotBlank
    private String email;
}
