package br.com.vetus.service;

import br.com.vetus.dao.IdosoDAO;
import br.com.vetus.dao.QuartoDAO;
import br.com.vetus.model.Idoso;
import br.com.vetus.model.Quarto;
import java.util.List;

public class IdosoService {
    private IdosoDAO idosoDAO = new IdosoDAO();
    private QuartoDAO quartoDAO = new QuartoDAO();

    public void cadastrarIdoso(Idoso idoso) {
        idosoDAO.salvar(idoso);
    }

    public boolean vincularAoQuarto(Long idosoId, Long quartoId) {
        Idoso idoso = idosoDAO.buscarPorId(idosoId);
        Quarto quarto = quartoDAO.buscarPorId(quartoId);
        
        if (idoso != null && quarto != null) {
            if (quarto.getListaIdosos().size() < quarto.getCapacidadeMaxima()) {
                idoso.setQuarto(quarto);
                idosoDAO.atualizar(idoso);
                return true;
            }
        }
        return false;
    }

    public void transferirQuarto(Long idosoId, Long novoQuartoId) {
        vincularAoQuarto(idosoId, novoQuartoId);
    }

    public List<Idoso> pesquisarPorNome(String nome) {
        return idosoDAO.buscarPorNome(nome);
    }
}
