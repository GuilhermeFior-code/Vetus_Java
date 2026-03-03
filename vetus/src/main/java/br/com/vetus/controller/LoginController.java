package br.com.vetus.controller;

import br.com.vetus.service.UsuarioService;
import br.com.vetus.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField emailField;
    @FXML private PasswordField senhaField;
    
    private UsuarioService usuarioService = new UsuarioService();

    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String senha = senhaField.getText();
        
        if (usuarioService.autenticar(email, senha) != null) {
            // Navegar para dashboard conforme perfil
        } else {
            AlertUtil.showError("Erro de Login", "Credenciais inválidas ou usuário inativo.");
        }
    }
}
