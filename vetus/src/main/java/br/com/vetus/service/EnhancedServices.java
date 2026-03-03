package br.com.vetus.service;

import br.com.vetus.dao.*;
import br.com.vetus.model.*;
import br.com.vetus.util.SessionManager;
import java.util.List;

class EnhancedIdosoService extends IdosoService {
    private IdosoDAO idosoDAO = new IdosoDAO();
    private AuditoriaService auditoriaService = new AuditoriaService();

    @Override
    public void cadastrarIdoso(Idoso idoso) {
        super.cadastrarIdoso(idoso);
        auditoriaService.registrarAcao(SessionManager.getUsuarioLogado(), "Cadastrou idoso: " + idoso.getNome());
    }

    @Override
    public boolean vincularAoQuarto(Long idosoId, Long quartoId) {
        boolean sucesso = super.vincularAoQuarto(idosoId, quartoId);
        if (sucesso) {
            auditoriaService.registrarAcao(SessionManager.getUsuarioLogado(), "Vinculou idoso ID " + idosoId + " ao quarto ID " + quartoId);
        }
        return sucesso;
    }
}

class EnhancedQuartoService extends QuartoService {
    private QuartoDAO quartoDAO = new QuartoDAO();
    private AuditoriaService auditoriaService = new AuditoriaService();

    @Override
    public void cadastrarQuarto(Quarto quarto) {
        super.cadastrarQuarto(quarto);
        auditoriaService.registrarAcao(SessionManager.getUsuarioLogado(), "Cadastrou quarto: " + quarto.getNumero());
    }
}
