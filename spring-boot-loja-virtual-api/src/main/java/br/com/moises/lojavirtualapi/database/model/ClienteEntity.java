package br.com.moises.lojavirtualapi.database.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private String email;
    private Integer cpf;

    @OneToMany(mappedBy = "cliente")
    private Set<PedidoEntity> pedidos  = new HashSet<>();


}
