package br.unipar.poo.service;

import br.unipar.poo.dao.ReservaDAO;
import br.unipar.poo.model.Reserva;

import java.util.List;

public class ReservaService {

    private ReservaDAO reservaDAO;

    public ReservaService(ReservaDAO reservaDAO) {
        this.reservaDAO = reservaDAO;
    }

    public Reserva salvarReserva(Reserva reserva) {

        if (reserva.getCliente() == null) {
            throw new RuntimeException(
                    "Cliente não encontrado.");
        }

        if (reserva.getQuarto() == null) {
            throw new RuntimeException(
                    "Quarto não encontrado.");
        }

        if (!reserva.getQuarto().isDisponivel()) {
            throw new RuntimeException(
                    "O quarto já está reservado.");
        }

        if (reserva.getDataSaida()
                .isBefore(reserva.getDataEntrada())) {

            throw new RuntimeException(
                    "A data de saída deve ser posterior à data de entrada.");
        }

        return reservaDAO.salvar(reserva);
    }

    public List<Reserva> listarTodos() {
        return reservaDAO.listarTodos();
    }

    public Reserva buscarPorId(Integer id) {
        return reservaDAO.buscarPorId(id);
    }

    public Reserva atualizarReserva(Reserva reserva) {
        return reservaDAO.atualizar(reserva);
    }

    public void removerReserva(Integer id) {
        reservaDAO.deletar(id);
    }

}
