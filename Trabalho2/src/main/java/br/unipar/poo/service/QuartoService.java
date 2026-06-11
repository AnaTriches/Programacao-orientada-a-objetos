package br.unipar.poo.service;

import br.unipar.poo.dao.QuartoDAO;
import br.unipar.poo.model.Quarto;

import java.util.List;

public class QuartoService {

    private QuartoDAO quartoDAO;

    public QuartoService(QuartoDAO quartoDAO) {
        this.quartoDAO = quartoDAO;
    }

    public Quarto salvarQuarto(Quarto quarto) {
        return quartoDAO.salvar(quarto);
    }

    public List<Quarto> listarTodos() {
        return quartoDAO.listarTodos();
    }

    public Quarto buscarPorId(Integer id) {
        return quartoDAO.buscarPorId(id);
    }

    public Quarto atualizarQuarto(Quarto quarto) {
        return quartoDAO.atualizar(quarto);
    }

    public void removerQuarto(Integer id) {
        quartoDAO.deletar(id);
    }
}