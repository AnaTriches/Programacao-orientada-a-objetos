package br.unipar.poo.service;

import br.unipar.poo.dao.ClienteDAO;
import br.unipar.poo.model.Cliente;

import java.util.List;

public class ClienteService {

    private ClienteDAO clienteDAO;

    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public Cliente salvarCliente(Cliente cliente) {
        return clienteDAO.salvar(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteDAO.listarTodos();
    }

    public Cliente buscarPorId(Integer id) {
        return clienteDAO.buscarPorId(id);
    }

    public Cliente atualizarCliente(Cliente cliente) {
        return clienteDAO.atualizar(cliente);
    }

    public void removerCliente(Integer id) {
        clienteDAO.deletar(id);
    }
}