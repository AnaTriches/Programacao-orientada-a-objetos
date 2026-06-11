package br.unipar.poo.dao.impl;

import br.unipar.poo.connection.ConnectionFactory;
import br.unipar.poo.dao.QuartoDAO;
import br.unipar.poo.model.Quarto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuartoDaoImpl implements QuartoDAO {

    @Override
    public Quarto salvar(Quarto entidade) {

        String sql = "INSERT INTO quarto (numero, tipo, disponivel) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, entidade.getNumero());
            ps.setString(2, entidade.getTipo());
            ps.setBoolean(3, entidade.isDisponivel());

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
    public List<Quarto> listarTodos() {

        String sql = "SELECT * FROM quarto ORDER BY numero";

        List<Quarto> quartos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Quarto quarto = new Quarto();

                quarto.setId(rs.getInt("id"));
                quarto.setNumero(rs.getInt("numero"));
                quarto.setTipo(rs.getString("tipo"));
                quarto.setDisponivel(rs.getBoolean("disponivel"));

                quartos.add(quarto);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return quartos;
    }

    @Override
    public Quarto buscarPorId(Integer id) {

        String sql = "SELECT * FROM quarto WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Quarto quarto = new Quarto();

                quarto.setId(rs.getInt("id"));
                quarto.setNumero(rs.getInt("numero"));
                quarto.setTipo(rs.getString("tipo"));
                quarto.setDisponivel(rs.getBoolean("disponivel"));

                return quarto;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public Quarto atualizar(Quarto entidade) {

        String sql =
                "UPDATE quarto SET numero = ?, tipo = ?, disponivel = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, entidade.getNumero());
            ps.setString(2, entidade.getTipo());
            ps.setBoolean(3, entidade.isDisponivel());
            ps.setInt(4, entidade.getId());

            ps.executeUpdate();

            return entidade;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deletar(Integer id) {

        String sql = "DELETE FROM quarto WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}