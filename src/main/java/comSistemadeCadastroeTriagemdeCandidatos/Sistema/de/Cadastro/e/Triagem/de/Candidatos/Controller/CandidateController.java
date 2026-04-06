package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Candidate;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository.CandidateRepository;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateRepository repository;

    @PostMapping
    public Candidate create(@RequestBody Candidate candidate) {
        return repository.save(candidate);
    }

    @GetMapping
    public List<Candidate> findAll() {
        return repository.findAll();
    }
}