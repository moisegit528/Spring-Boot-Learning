package br.com.moises.lojavirtualapi.database.repository;

import br.com.moises.lojavirtualapi.database.model.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, UUID>{
}
