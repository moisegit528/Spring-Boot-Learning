package br.com.moises.lojavirtualapi.database.repository;

import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClienteRepository extends JpaRepository<ClienteEntity, UUID> {

    ClienteEntity findByEmail(String email);

}
