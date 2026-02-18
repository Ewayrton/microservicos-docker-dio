package dio.microservicos.docker.controller;

import dio.microservicos.docker.model.Dados;
import dio.microservicos.docker.service.DadosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DadosController {

    @Autowired
    private DadosService service;

    @GetMapping("/")
    public String index() {
        try {
            // Delega a regra de negócio para o Service
            Dados dadosSalvos = service.gerarESalvarDados();

            // Monta a resposta HTML (replicando o echo do PHP)
            return "<html><body>" +
                    "Versao Atual do Java/Spring: " + System.getProperty("java.version") + "<br>" +
                    "New record created successfully<br>" +
                    "Host: " + dadosSalvos.getHost() +
                    "</body></html>";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}