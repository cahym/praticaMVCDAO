package main.java.br.ufscar.web.dao;

import main.java.br.ufscar.web.database.ConnectionFactory;
import main.java.br.ufscar.web.model.Empregado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpregadoDAO{
    public void salvar(Empregado empregado){
        String sql = 
        "INSERT INTO Empregado (nome, cargo, salario) VALUES (?, ?, ?)";

        try(
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setString(1, empregado.getNome());
            ps.setString(2, empregado.getCargo());
            ps.setDouble(3, empregado.getSalario());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar empregado no banco de dados.", e);
        }
    }

    public List<Empregado> listar(){
        String sql = 
        "SELECT id, nome, cargo, salario FROM empregado1 ORDER BY id";

        List<Empregado> empregados = new ArrayList<>();
        try(
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ){
            while(rs.next()){
                Empregado empregado = new Empregado(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("cargo"),
                    rs.getDouble("salario")
                );
                empregados.add(empregado);
            }
            return empregados;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar empregados no banco de dados.", e);
        }
    }
}

