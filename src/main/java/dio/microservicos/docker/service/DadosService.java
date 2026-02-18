package dio.microservicos.docker.service;

import dio.microservicos.docker.model.Dados;
import dio.microservicos.docker.repository.DadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Random;
import java.util.UUID;

@Service
public class DadosService {

    @Autowired
    private DadosRepository repository;

    public Dados gerarESalvarDados() throws UnknownHostException {
        // Lógica de negócio: capturar Hostname
        String hostName = InetAddress.getLocalHost().getHostName();

        // Lógica de negócio: gerar valores aleatórios (regra do index.php)
        int valorRand1 = new Random().nextInt(999) + 1;
        String valorRand2 = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Criação da entidade
        Dados dados = new Dados(
                valorRand1,
                valorRand2, // Nome
                valorRand2, // Sobrenome
                valorRand2, // Endereco
                valorRand2, // Cidade
                hostName    // Host
        );

        // Persistência
        return repository.save(dados);
    }
}