package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Job;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Repository.JobRepository;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepository repository;

    @PostMapping
    public Job create(@RequestBody Job job) {
        return repository.save(job);
    }

    @GetMapping
    public List<Job> findAll() {
        return repository.findAll();
    }
}