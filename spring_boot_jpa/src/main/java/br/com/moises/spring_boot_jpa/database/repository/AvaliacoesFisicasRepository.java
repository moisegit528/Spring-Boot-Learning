package br.com.moises.spring_boot_jpa.database.repository;

import br.com.moises.spring_boot_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.moises.spring_boot_jpa.dto.AvaliacoesFisicasProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

import java.util.List;

public interface AvaliacoesFisicasRepository extends JpaRepository<AvaliacoesFisicasEntity, Integer> {

    @NativeQuery(value = """
            SELECT a.id                                 idAluno,
                   a.nome                               nomeAluno,
                   af.id                                idAvaliacao,
                   af.peso                              peso,
                   af.altura                            altura,
                   af.percentual_gordura_corporal       percentualGorduraCorporal
            FROM avaliacoes_fisicas_entity af
            INNER JOIN alunos_entity a
            ON a.avaliacao_fisica_id = af.id           
            """)
    List<AvaliacoesFisicasProjection> getAllAvaliacoes();

    @NativeQuery(value = """
            SELECT a.id                                 idAluno,
                   a.nome                               nomeAluno,
                   af.id                                idAvaliacao,
                   af.peso                              peso,
                   af.altura                            altura,
                   af.percentual_gordura_corporal       percentualGorduraCorporal
            FROM avaliacoes_fisicas_entity af
            INNER JOIN alunos_entity a
            ON a.avaliacao_fisica_id = af.id           
            """,
    countQuery = """
            SELECT count(af.id)
            FROM avaliacoes_fisicas_entity af
            INNER JOIN alunos_entity a
            ON a.avaliacao_fisica_id = af.id
            """)
    Page<AvaliacoesFisicasProjection> getAllAvaliacoesPage(PageRequest pageable);
}
