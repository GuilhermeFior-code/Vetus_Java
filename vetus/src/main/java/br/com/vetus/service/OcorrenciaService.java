package br.com.vetus.service;

import br.com.vetus.dao.OcorrenciaDAO;
import br.com.vetus.model.Ocorrencia;
import java.util.List;

public class OcorrenciaService {
    private OcorrenciaDAO ocorrenciaDAO = new OcorrenciaDAO();

    public void registrarOcorrencia(Ocorrencia ocorrencia) {
        ocorrenciaDAO.salvar(ocorrencia);
    }

    public List<Ocorrencia> listarHistoricoPorIdoso(Long idosoId) {
        return ocorrenciaDAO.listarPorIdoso(idosoId);
    }
}
