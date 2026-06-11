package br.unipar.poo.dao.impl;

import br.unipar.poo.connection.ConnectionFactory;
import br.unipar.poo.dao.ReservaDAO;
import br.unipar.poo.model.Cliente;
import br.unipar.poo.model.Quarto;
import br.unipar.poo.model.Reserva;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDaoImpl implements ReservaDAO {

    @Override
    public Reserva salvar(Reserva entidade) {

        String sql = """
                INSERT INTO reserva
                (cliente_id, quarto_id, data_entrada, data_saida)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, entidade.getCliente().getId());
            ps.setInt(2, entidade.getQuarto().getId());
            ps.setDate(3, Date.valueOf(entidade.getDataEntrada()));
            ps.setDate(4, Date.valueOf(entidade.getDataSaida()));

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
    public List<Reserva> listarTodos() {

        String sql = "SELECT * FROM reserva";

        List<Reserva> reservas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Reserva reserva = new Reserva();

                reserva.setId(rs.getInt("id"));

                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));

                Quarto quarto = new Quarto();
                quarto.setId(rs.getInt("quarto_id"));

                reserva.setCliente(cliente);
                reserva.setQuarto(quarto);

                reserva.setDataEntrada(
                        rs.getDate("data_entrada").toLocalDate());

                reserva.setDataSaida(
                        rs.getDate("data_saida").toLocalDate());

                reservas.add(reserva);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return reservas;
    }

    @Override
    public Reserva buscarPorId(Integer id) {

        String sql = "SELECT * FROM reserva WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Reserva reserva = new Reserva();

                reserva.setId(rs.getInt("id"));

                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));

                Quarto quarto = new Quarto();
                quarto.setId(rs.getInt("quarto_id"));

                reserva.setCliente(cliente);
                reserva.setQuarto(quarto);

                reserva.setDataEntrada(
                        rs.getDate("data_entrada").toLocalDate());

                reserva.setDataSaida(
                        rs.getDate("data_saida").toLocalDate());

                return reserva;
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public Reserva atualizar(Reserva entidade) {

        String sql = """
                UPDATE reserva
                SET cliente_id = ?,
                    quarto_id = ?,
                    data_entrada = ?,
                    data_saida = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, entidade.getCliente().getId());
            ps.setInt(2, entidade.getQuarto().getId());
            ps.setDate(3, Date.valueOf(entidade.getDataEntrada()));
            ps.setDate(4, Date.valueOf(entidade.getDataSaida()));
            ps.setInt(5, entidade.getId());

            ps.executeUpdate();

            return entidade;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deletar(Integer id) {

        String sql = "DELETE FROM reserva WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}