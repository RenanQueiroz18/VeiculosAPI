package br.com.apis.veiculo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.apis.veiculo.model.Requisicao;
import br.com.apis.veiculo.repository.RequisicaoRepository;

@RestController
@RequestMapping("/saudacao")
public class SaudacaoController {

    private final RequisicaoRepository repository;

    public SaudacaoController(RequisicaoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("mensagem") 
    public String saudacao(@RequestParam String periodo) {
        registrarRequisicao(periodo);

        return switch (periodo.toLowerCase()) {
            case "manha", "dia" -> "Bom dia!";
            case "tarde" -> "Boa tarde!";
            case "noite" -> "Boa noite!";
            default -> "Período inválido! Use: manha, dia, tarde ou noite.";
        };
    }

    @GetMapping("count")
    public Long getQuantidade(@RequestParam String periodo) {
        Requisicao req = repository.findByPeriodo(periodo)
            .orElse(new Requisicao(periodo, 0L));
        return req.getQuantidade();
    }

    private void registrarRequisicao(String periodo) {
        Requisicao req = repository.findByPeriodo(periodo)
                .orElse(new Requisicao(periodo, 0L));
        req.setQuantidade(req.getQuantidade() + 1);
        repository.save(req);
    }
}
