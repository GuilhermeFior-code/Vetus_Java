package br.com.vetus.service;

import br.com.vetus.dao.QuartoDAO;
import br.com.vetus.model.Quarto;
import java.util.List;

public class QuartoService {
    private QuartoDAO quartoDAO = new QuartoDAO();

    public void cadastrarQuarto(Quarto quarto) {
        quartoDAO.salvar(quarto);
    }

    public void editarQuarto(Quarto quarto) {
        quartoDAO.atualizar(quarto);
    }

    public void excluirQuarto(Long id) {
        quartoDAO.excluir(id);
    }

    public boolean verificarCapacidadeDisponivel(Long quartoId) {
        Quarto quarto = quartoDAO.buscarPorId(quartoId);
        if (quarto != null) {
            return quarto.getListaIdosos().size() < quarto.getCapacidadeMaxima();
        }
        return false;
    }

    public List<Quarto> listarQuartosComOcupacao() {
        return quartoDAO.listarTodos();
    }
}
