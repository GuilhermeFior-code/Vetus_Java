package br.com.vetus.util;

import br.com.vetus.model.PerfilUsuario;
import br.com.vetus.model.Usuario;

public class PermissaoUtil {
    public static boolean temPermissao(PerfilUsuario... perfisPermitidos) {
        Usuario usuario = SessionManager.getUsuarioLogado();
        if (usuario == null) return false;
        
        for (PerfilUsuario perfil : perfisPermitidos) {
            if (usuario.getPerfil() == perfil) return true;
        }
        return false;
    }
}
