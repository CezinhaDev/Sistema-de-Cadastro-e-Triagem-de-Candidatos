package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Application;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Candidate;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Job;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository.ApplicationRepository;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository.CandidateRepository;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository.JobRepository;

// service para lidar com a lógica de negócios relacionada às aplicações dos candidatos às vagas de emprego

@Service
public class ApplicationService {

    @Autowired
    private CandidateRepository candidateRepo;

    @Autowired
    private JobRepository jobRepo;

    @Autowired
    private ApplicationRepository applicationRepo;

    public List<Application> getRankingByJob(Long jobId) {
    return applicationRepo.findByJobIdOrderByScoreDesc(jobId);
    }

    public Application apply(Long candidateId, Long jobId) {

        Candidate c = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidato não encontrado"));

        Job j = jobRepo.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));

        Application app = new Application();
        app.setCandidate(c);
        app.setJob(j);

        int score = calculateScore(c.getSkills(), j.getRequiredSkills());
        app.setScore(score);

        app.setStatus("APPLIED");

        return applicationRepo.save(app);
    }

    private int calculateScore(String candidateSkills, String requiredSkills) {
        int score = 0;

        for (String skill : requiredSkills.split(",")) {
            if (candidateSkills.toLowerCase().contains(skill.trim().toLowerCase())) {
                score += 10;
            }
        }

        return score;
    }
}