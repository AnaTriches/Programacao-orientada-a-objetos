package br.unipar.poo.dao.impl;

import br.unipar.poo.connection.ConnectionFactory;
import br.unipar.poo.dao.ClienteDAO;
import br.unipar.poo.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoImpl implements ClienteDAO {

    @Override
    public Cliente salvar(Cliente entidade) {

        String sql = "INSERT INTO cliente (nome, cpf) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps =
                    conn.prepareStatement(sql,
                            Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, entidade.getNome());
            ps.setString(2, entidade.getCpf());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                entidade.setId(rs.getInt(1));
            }

            return entidade;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Cliente> listarTodos() {

        String sql = "SELECT * FROM cliente ORDER BY nome";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));

                clientes.add(cliente);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return clientes;
    }

    @Override
    public Cliente buscarPorId(Integer id) {

        String sql = "SELECT * FROM cliente WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));

                return cliente;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public Cliente atualizar(Cliente entidade) {

        String sql =
                "UPDATE cliente SET nome = ?, cpf = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, entidade.getNome());
            ps.setString(2, entidade.getCpf());
            ps.setInt(3, entidade.getId());

            ps.executeUpdate();

            return entidade;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deletar(Integer id) {

        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}