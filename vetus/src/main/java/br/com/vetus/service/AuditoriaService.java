package br.com.vetus.service;

import br.com.vetus.dao.AuditoriaDAO;
import br.com.vetus.model.Auditoria;
import br.com.vetus.model.Usuario;
import java.time.LocalDateTime;

public class AuditoriaService {
    private AuditoriaDAO auditoriaDAO = new AuditoriaDAO();

    public void registrarAcao(Usuario usuario, String acao) {
        Auditoria auditoria = new Auditoria();
        auditoria.setUsuario(usuario);
        auditoria.setAcao(acao);
        auditoria.setDataHora(LocalDateTime.now());
        auditoriaDAO.salvar(auditoria);
    }
}
