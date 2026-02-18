package dio.microservicos.docker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "dados")
public class Dados implements Serializable {

    @Id
    private Integer alunoID; // Mapeado como ID para satisfazer o JPA
    private String nome;
    private String sobrenome;
    private String endereco;
    private String cidade;
    private String host;

    // Construtores, Getters e Setters
    public Dados() {}

    public Dados(Integer alunoID, String nome, String sobrenome, String endereco, String cidade, String host) {
        this.alunoID = alunoID;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.endereco = endereco;
        this.cidade = cidade;
        this.host = host;
    }

    public Integer getAlunoID() {
        return alunoID;
    }

    public void setAlunoID(Integer alunoID) {
        this.alunoID = alunoID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }
}