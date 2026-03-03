package br.com.vetus.service;

import br.com.vetus.dao.MedicamentoDAO;
import br.com.vetus.model.AdministracaoMedicamento;
import br.com.vetus.model.Medicamento;
import br.com.vetus.model.StatusMedicamento;
import java.time.LocalTime;
import java.time.Duration;
import java.util.List;

public class MedicamentoService {
    private MedicamentoDAO medicamentoDAO = new MedicamentoDAO();

    public void cadastrarMedicamento(Medicamento medicamento) {
        medicamentoDAO.salvar(medicamento);
    }

    public void registrarAdministracao(AdministracaoMedicamento administracao) {
        // Logica para salvar a administracao no historico
    }

    public boolean verificarAtraso(Medicamento medicamento, LocalTime horarioReal) {
        Duration atraso = Duration.between(medicamento.getHorarioPrescrito(), horarioReal);
        return atraso.toMinutes() > 30;
    }

    public void gerarRelatorioMedicamentos() {
        // Logica de geracao de relatorio
    }
}
