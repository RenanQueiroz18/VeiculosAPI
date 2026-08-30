package br.com.apis.veiculo.repository;

import br.com.apis.veiculo.model.Requisicao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RequisicaoRepository extends JpaRepository<Requisicao, Long> {
    Optional<Requisicao> findByPeriodo(String periodo);
}
