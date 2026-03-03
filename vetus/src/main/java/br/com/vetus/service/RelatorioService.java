package br.com.vetus.service;

import br.com.vetus.dao.QuartoDAO;
import br.com.vetus.dao.IdosoDAO;

public class RelatorioService {
    private QuartoDAO quartoDAO = new QuartoDAO();
    private IdosoDAO idosoDAO = new IdosoDAO();

    public void gerarRelatorioGeralInstituicao() {
        // Logica para listar quartos, capacidade, quantidade de idosos e nomes
    }

    public void exportarAgendaDiariaIdoso(Long idosoId) {
        // Logica para exportar atividades e medicamentos do dia
    }
}
