package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

      List<Application> findByJobIdOrderByScoreDesc(Long jobId);

}