package main.java.br.ufscar.web.service;

import dao.EmpregadoDAO;
import dto.EmpregadoDTO;
import model.Empregado;

import java.util.List;

public class EmpregadoService {

    private final EmpregadoDAO dao = new EmpregadoDAO();

    public List<EmpregadoDTO> listar() {
        return dao.listar()
                .stream()
                .map(this::paraDTO)
                .toList();
    }

    public void cadastrar(EmpregadoDTO dados) {
        if (dados == null || dados.nome() == null || dados.nome().isBlank()
                || dados.cargo() == null || dados.cargo().isBlank()) {
            throw new IllegalArgumentException("Nome e cargo são obrigatórios.");
        }

        if (!Double.isFinite(dados.salario()) || dados.salario() <= 0) {
            throw new IllegalArgumentException("Salário deve ser maior que zero.");
        }

        // DTO -> Model
        Empregado empregado = new Empregado(
                dados.nome().trim(),
                dados.cargo().trim(),
                dados.salario()
        );

        // Model -> DAO -> Banco de Dados
        dao.salvar(empregado);
    }

    private EmpregadoDTO paraDTO(Empregado empregado) {
        return new EmpregadoDTO(
                empregado.getId(),
                empregado.getNome(),
                empregado.getCargo(),
                empregado.getSalario()
        );
    }
}
