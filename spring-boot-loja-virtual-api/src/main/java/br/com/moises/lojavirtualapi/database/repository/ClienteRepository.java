package br.com.moises.lojavirtualapi.database.repository;

import br.com.moises.lojavirtualapi.database.model.ClienteEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClienteRepository extends JpaRepository<ClienteEntity, UUID> {

    ClienteEntity findByEmail(String email);
    Optional<ClienteEntity> deleteByEmail(String email);
    Optional<ClienteEntity> findByCpf(Integer cpf);

}
