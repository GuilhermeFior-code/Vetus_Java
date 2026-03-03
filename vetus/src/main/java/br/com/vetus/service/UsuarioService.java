package br.com.vetus.service;

import br.com.vetus.dao.UsuarioDAO;
import br.com.vetus.model.PerfilUsuario;
import br.com.vetus.model.Usuario;

public class UsuarioService {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario autenticar(String email, String senha) {
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        if (usuario != null && usuario.getSenha().equals(senha) && usuario.isAtivo()) {
            return usuario;
        }
        return null;
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarioDAO.salvar(usuario);
    }

    public void definirPermissao(Long usuarioId, PerfilUsuario perfil) {
        Usuario usuario = usuarioDAO.buscarPorId(usuarioId);
        if (usuario != null) {
            usuario.setPerfil(perfil);
            usuarioDAO.atualizar(usuario);
        }
    }
}
