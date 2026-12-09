package br.com.moises.spring_boot_jpa.service;

import br.com.moises.spring_boot_jpa.database.model.AlunosEntity;
import br.com.moises.spring_boot_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.moises.spring_boot_jpa.database.model.TreinosEntity;
import br.com.moises.spring_boot_jpa.database.repository.AlunosRepository;
import br.com.moises.spring_boot_jpa.database.repository.AvaliacoesFisicasRepository;
import br.com.moises.spring_boot_jpa.database.repository.TreinosRepository;
import br.com.moises.spring_boot_jpa.dto.AlunoDto;
import br.com.moises.spring_boot_jpa.exception.NotFoundException;
import br.com.moises.spring_boot_jpa.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final AlunosRepository alunosRepository;
    private final AvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final TreinosRepository treinosRepository;

    public void criarAluno(AlunoDto alunoDto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(alunoDto.getEmail())
                .orElse(null);

        if (aluno != null){
            throw new BadRequestException("Já existe um aluno cadastrado com esse e-mail");
        }

        alunosRepository.save(AlunosEntity.builder()
                        .nome(alunoDto.getNome())
                        .email(alunoDto.getEmail())
                .build());
    }
    // CONSULTAR AVALIAÇÃO DO ALUNO (Tem avaliação ou não)
    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer alunoId) throws NotFoundException{
        AlunosEntity aluno =  alunosRepository.findById(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacaoFisica();
        if (avaliacao == null){
            throw new NotFoundException("Avaliação física não encontrada para este aluno");
        }
        return avaliacao;
    }

    @Transactional
    public void deletarAluno(Integer alunoId) throws NotFoundException{
        AlunosEntity aluno =  alunosRepository.findById(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        // 1. deletar treinos
        List<Integer> treinosAlunoIds = aluno.getTreinos().stream()
                .map(TreinosEntity::getId)
                .toList();
        treinosRepository.deleteAllById(treinosAlunoIds);
        // 2. deletar aluno
        alunosRepository.deleteById(alunoId);
        // 3. deletar avaliações
        avaliacoesFisicasRepository.deleteById(aluno.getAvaliacaoFisica().getId());
    }

}
