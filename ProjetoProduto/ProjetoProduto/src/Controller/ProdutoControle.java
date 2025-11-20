package Controller;

import DAO.ProdutoDAO;
import Model.modeloProduto;

import java.sql.SQLException;
import java.util.List;

public class ProdutoControle {
    
    
    ProdutoDAO prod = new ProdutoDAO();
    
    public void cadastrarProduto(modeloProduto produto) throws SQLException, ClassNotFoundException {
        prod.cadastrar(produto);
    }
    
    public void deletarProduto(modeloProduto produto) throws SQLException, ClassNotFoundException {
        prod.deletar(produto);
    }
    
    public void atualizarProduto(modeloProduto produto) throws SQLException, ClassNotFoundException {
        prod.atualizar(produto);
    }
    
    public void consultarByIdProduto(modeloProduto produto) throws SQLException, ClassNotFoundException {
        prod.consultarById(produto);
    }
    
    public List<modeloProduto> ListarProdutos() throws SQLException, ClassNotFoundException {
        return prod.consultarTodos();
    }
}
