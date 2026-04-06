package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    
}
