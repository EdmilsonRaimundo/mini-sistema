package controlo;

import java.util.ArrayList;
import modelo.LoginUsuario;

public class LoginUsuarioControlo {
    ArrayList<LoginUsuario> usuarios = new ArrayList<>(); 
    
    public LoginUsuarioControlo() {
        // usuario padrão
        usuarios.add(new LoginUsuario("admin", "123"));
    }
    
    // valida login
    public boolean validarLogin(String nome, String senha) { 
        for (LoginUsuario u: usuarios) {
            if (u.getNome().equalsIgnoreCase(nome) && u.getSenha().equalsIgnoreCase(senha)) {
                return true; // acesso permitido;
            } 
        }
        return false;
    }
}
