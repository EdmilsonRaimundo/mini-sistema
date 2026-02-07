package controlo;

import java.util.ArrayList;
import modelo.CadastroCliente;

public class CadastroClienteControlo {

    private ArrayList<CadastroCliente> clientes = new ArrayList<>();

    // metodo de salvar dados
    public void salvarCliente(String nome, String email, String contacto) {
        CadastroCliente cliente = new CadastroCliente(nome, email, contacto);
        clientes.add(cliente);
    }

    // metodo para listr clientes
    public ArrayList<CadastroCliente> listar() {
        return clientes;
    }

    public void editarCliente(int index, String nome, String email, String contacto) {
        CadastroCliente c = listar().get(index);

        c.setNome(nome);
        c.setEmail(email);
        c.setContacto(contacto);
    }
    
    public void eliminarCliente(int index) {
        listar().remove(index);
    }
}