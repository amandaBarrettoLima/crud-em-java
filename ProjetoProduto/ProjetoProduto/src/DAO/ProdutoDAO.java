package DAO;

import Model.modeloProduto;
import util.ConectaBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.*;

public class ProdutoDAO {
    
        public void cadastrar(modeloProduto produto) throws ClassNotFoundException, SQLException {
        Connection con = ConectaBanco.getConexao();
        PreparedStatement comando = con.prepareStatement("insert into produto(descricao, preco, qtdestoque, fornecedor) values(?,?,?,?)");
        comando.setString(1, produto.getDescricao());
        comando.setDouble(2, produto.getPreco());
        comando.setInt(3, produto.getQtdestoque());
        comando.setString(4, produto.getFornecedor());
        comando.execute();
        con.close();
    }
    
    public void deletar (modeloProduto produto) throws ClassNotFoundException, SQLException {
        Connection con = ConectaBanco.getConexao();
        PreparedStatement comando = con.prepareStatement("delete from produto where id = ?");
        comando.setInt(1, produto.getId());
        comando.execute();
        con.close();
    }
    
    public void atualizar(modeloProduto produto) throws ClassNotFoundException, SQLException {
        Connection con = ConectaBanco.getConexao();
        PreparedStatement comando = con.prepareStatement("update produto set descricao = ?, preco = ?, qtdestoque = ?, fornecedor = ? where id = ?");
        comando.setString(1, produto.getDescricao());
        comando.setDouble(2, produto.getPreco());
        comando.setInt(3, produto.getQtdestoque());
        comando.setString(4, produto.getFornecedor());
        comando.setInt(5, produto.getId());
        comando.execute();
        con.close();
    }

    public modeloProduto consultarById(modeloProduto produto) throws SQLException, ClassNotFoundException {
        Connection con = ConectaBanco.getConexao();
        String SQL = "select * from produto where id = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, produto.getId());
        ResultSet resultado = comando.executeQuery();
        
        modeloProduto prod = new modeloProduto();
        if (resultado.next()) {
            prod.setId(resultado.getInt("id"));
            prod.setDescricao(resultado.getString("descricao"));
            prod.setPreco(resultado.getDouble("preco"));
            prod.setQtdestoque(resultado.getInt("qtdestoque"));
            prod.setFornecedor(resultado.getString("fornecedor"));
        }
        con.close();
        return prod;
    }
    
        public List<modeloProduto> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = ConectaBanco.getConexao();
        String SQL = "select * from produto";
        PreparedStatement comando = con.prepareStatement(SQL);        
        ResultSet rs = comando.executeQuery();        
        List<modeloProduto> lprod = new ArrayList<modeloProduto>();
        int cont = 0;
        while(rs.next()){
            modeloProduto prod = new modeloProduto();
            prod.setId(rs.getInt("id"));
            prod.setDescricao(rs.getString("descricao"));
            prod.setPreco(rs.getDouble("preco")); 
            prod.setQtdestoque(rs.getInt("qtdestoque"));
            prod.setFornecedor(rs.getString("fornecedor"));
            lprod.add(prod);
        }
        con.close();
        return lprod;
    }    
    
}
