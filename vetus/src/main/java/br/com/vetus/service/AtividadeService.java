package br.com.vetus.service;

import br.com.vetus.dao.AtividadeDAO;
import br.com.vetus.model.Atividade;
import java.time.LocalDate;

public class AtividadeService {
    private AtividadeDAO atividadeDAO = new AtividadeDAO();

    public void cadastrarCotidianoPadrao(Atividade atividade) {
        atividadeDAO.salvar(atividade);
    }

    public void gerarCotidianoDiario(Long idosoId) {
        // Logica para criar as atividades do dia baseadas no padrao
    }

    public void marcarAtividadeRealizada(Long atividadeId) {
        Atividade atividade = atividadeDAO.buscarPorId(atividadeId);
        if (atividade != null && atividade.getDataReferencia().equals(LocalDate.now())) {
            atividade.setRealizada(true);
            atividadeDAO.atualizar(atividade);
        }
    }

    public void ajustarAtividadeSomenteNoDiaAtual(Atividade atividade) {
        if (atividade.getDataReferencia().equals(LocalDate.now())) {
            atividadeDAO.atualizar(atividade);
        }
    }
}
