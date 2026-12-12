package br.com.moises.lojavirtualapi.Dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ErroResponseDto {

    private String message;
    private Integer status;
}
