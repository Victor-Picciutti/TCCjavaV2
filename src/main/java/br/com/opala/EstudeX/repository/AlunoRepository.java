package br.com.opala.EstudeX.repository;

import br.com.opala.EstudeX.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Integer>
{
    @Query(SELECT * FROM TBL_ALUNO AS a WHERE a.idUtilizador IN ( SELECT u.idUtilizador
                FROM TBL_UTILIZADOR AS u
                WHERE u.idTipoUtilizador = 5
);)
    List<Aluno> findAllAlunos();
}