package br.com.moises.spring_boot_jpa.service;

import br.com.moises.spring_boot_jpa.database.model.AlunosEntity;
import br.com.moises.spring_boot_jpa.database.model.ExerciciosEntity;
import br.com.moises.spring_boot_jpa.database.model.TreinosEntity;
import br.com.moises.spring_boot_jpa.database.repository.AlunosRepository;
import br.com.moises.spring_boot_jpa.database.repository.ExerciciosRepository;
import br.com.moises.spring_boot_jpa.database.repository.TreinosRepository;
import br.com.moises.spring_boot_jpa.dto.TreinoDto;
import br.com.moises.spring_boot_jpa.exception.BadRequestException;
import br.com.moises.spring_boot_jpa.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TreinoService {

    private final AlunosRepository alunosRepository;
    private final ExerciciosRepository exerciciosRepository;
    private final TreinosRepository treinosRepository;

    public void criarTreino(TreinoDto treinoDto) throws NotFoundException, BadRequestException {
        Set<ExerciciosEntity> exercicios = new HashSet<>();

        AlunosEntity aluno = alunosRepository.findById(treinoDto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        TreinosEntity treino = treinosRepository.findByNomeAndAlunoId(treinoDto.getNome(), treinoDto.getAlunoId())
                .orElse(null);

        if (treino != null) {
            throw new BadRequestException("Já existe um treino com esse nome para esse aluno");
        }

        for (Integer exercicioId : treinoDto.getExerciciosIds() ) {
            ExerciciosEntity exercicio = exerciciosRepository.findById(exercicioId)
                    .orElseThrow(() -> new NotFoundException(String.format("Exercício não encontrado", exercicioId)));

            exercicios.add(exercicio);
        }

        treino = TreinosEntity.builder()
                .nome(treinoDto.getNome())
                .aluno(aluno)
                .exercicios(exercicios)
                .build();

        treinosRepository.save(treino);
    }

}
