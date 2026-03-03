package br.com.vetus.controller;

import br.com.vetus.service.*;
import javafx.fxml.FXML;

class QuartoController {
    private QuartoService quartoService = new QuartoService();
    @FXML private void handleSalvar() {}
}

class IdosoController {
    private IdosoService idosoService = new IdosoService();
    @FXML private void handleSalvar() {}
}

class MedicamentoController {
    private MedicamentoService medicamentoService = new MedicamentoService();
    @FXML private void handleSalvar() {}
}

class AtividadeController {
    private AtividadeService atividadeService = new AtividadeService();
    @FXML private void handleSalvar() {}
}

class OcorrenciaController {
    private OcorrenciaService ocorrenciaService = new OcorrenciaService();
    @FXML private void handleSalvar() {}
}

class RelatorioController {
    private RelatorioService relatorioService = new RelatorioService();
    @FXML private void handleGerarRelatorio() {}
}
