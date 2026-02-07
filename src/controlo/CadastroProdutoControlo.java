package controlo;

import java.util.ArrayList;
import modelo.CadastroProduto;

public class CadastroProdutoControlo {
    private ArrayList<CadastroProduto> produtos = new ArrayList<>();

    // metodo de salvar dados
    public void salvarProduto(String nome, String preco, String quantidade) {
        CadastroProduto produto = new CadastroProduto(nome, preco, quantidade);
        produtos.add(produto);
    }

    // metodo para listr clientes
    public ArrayList<CadastroProduto> listar() {
        return produtos;
    }

    public void editarProduto(int index, String nome, String preco, String quantidade) {

        CadastroProduto p = listar().get(index);

        p.setNome(nome);
        p.setPreco(preco);
        p.setQuantidade(quantidade);
    }
    
    public void eliminarProduto(int index) {
        listar().remove(index);
    }
}
