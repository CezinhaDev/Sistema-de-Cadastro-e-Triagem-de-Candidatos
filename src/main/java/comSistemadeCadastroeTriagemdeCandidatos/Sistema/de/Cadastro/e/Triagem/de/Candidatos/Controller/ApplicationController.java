package comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Enity.Application;
import comSistemadeCadastroeTriagemdeCandidatos.Sistema.de.Cadastro.e.Triagem.de.Candidatos.Service.ApplicationService;
 
// controller para lidar com as requisições relacionadas às aplicações dos candidatos às vagas de emprego

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    // aplicar candidato
    @PostMapping("/apply")
    public Application apply(@RequestParam Long candidateId,
                             @RequestParam Long jobId) {

        return service.apply(candidateId, jobId);
    }

    // 🔥 ESSE CARA AQUI QUE FALTA
    @GetMapping("/job/{jobId}")
    public List<Application> getRanking(@PathVariable Long jobId) {
        return service.getRankingByJob(jobId);
    }
}