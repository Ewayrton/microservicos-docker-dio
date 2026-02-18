package dio.microservicos.docker.repository;

import dio.microservicos.docker.model.Dados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DadosRepository extends JpaRepository<Dados, Integer> {
}