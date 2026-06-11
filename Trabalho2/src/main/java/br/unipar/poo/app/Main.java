package br.unipar.poo.app;

import java.time.format.DateTimeFormatter;
import br.unipar.poo.dao.impl.ClienteDaoImpl;
import br.unipar.poo.dao.impl.QuartoDaoImpl;
import br.unipar.poo.dao.impl.ReservaDaoImpl;
import br.unipar.poo.model.Cliente;
import br.unipar.poo.model.Quarto;
import br.unipar.poo.model.Reserva;
import br.unipar.poo.service.ClienteService;
import br.unipar.poo.service.QuartoService;
import br.unipar.poo.service.ReservaService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClienteService clienteService =
                new ClienteService(new ClienteDaoImpl());

        QuartoService quartoService =
                new QuartoService(new QuartoDaoImpl());

        ReservaService reservaService =
                new ReservaService(new ReservaDaoImpl());

        int opcao;

        do {

            System.out.println("\n===== SISTEMA HOTEL =====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Cadastrar Quarto");
            System.out.println("4 - Listar Quartos");
            System.out.println("5 - Fazer Reserva");
            System.out.println("6 - Listar Reservas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    Cliente cliente = new Cliente();

                    System.out.print("Nome: ");
                    cliente.setNome(scanner.nextLine());

                    System.out.print("CPF: ");
                    cliente.setCpf(scanner.nextLine());

                    clienteService.salvarCliente(cliente);

                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:

                    for (Cliente c : clienteService.listarTodos()) {

                        System.out.println(
                                c.getId() + " - " +
                                        c.getNome() + " - " +
                                        c.getCpf()
                        );
                    }

                    break;

                case 3:

                    Quarto quarto = new Quarto();

                    System.out.print("Número do quarto: ");
                    quarto.setNumero(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Tipo: ");
                    quarto.setTipo(scanner.nextLine());

                    quarto.setDisponivel(true);

                    quartoService.salvarQuarto(quarto);

                    System.out.println("Quarto cadastrado com sucesso!");
                    break;

                case 4:

                    for (Quarto q : quartoService.listarTodos()) {

                        System.out.println(
                                q.getId() + " - Quarto " +
                                        q.getNumero() +
                                        " - " + q.getTipo() +
                                        " - Disponível: " +
                                        q.isDisponivel()
                        );
                    }

                    break;

                case 5:

                    Reserva reserva = new Reserva();

                    System.out.print("ID do Cliente: ");
                    int idCliente = scanner.nextInt();

                    System.out.print("ID do Quarto: ");
                    int idQuarto = scanner.nextInt();
                    scanner.nextLine();

                    Cliente cli =
                            clienteService.buscarPorId(idCliente);

                    Quarto qua =
                            quartoService.buscarPorId(idQuarto);

                    reserva.setCliente(cli);
                    reserva.setQuarto(qua);

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("dd/MM/yyyy");

                    System.out.print("Data de entrada (dd/MM/yyyy): ");
                    reserva.setDataEntrada(
                            LocalDate.parse(scanner.nextLine(), formatter));

                    System.out.print("Data de saída (dd/MM/yyyy): ");
                    reserva.setDataSaida(
                            LocalDate.parse(scanner.nextLine(), formatter));

                    reservaService.salvarReserva(reserva);

                    System.out.println("Reserva realizada com sucesso!");
                    break;

                case 6:

                    for (Reserva r : reservaService.listarTodos()) {

                        System.out.println(
                                "Reserva ID: " + r.getId() +
                                        " | Cliente ID: " +
                                        r.getCliente().getId() +
                                        " | Quarto ID: " +
                                        r.getQuarto().getId() +
                                        " | Entrada: " +
                                        r.getDataEntrada() +
                                        " | Saída: " +
                                        r.getDataSaida()
                        );
                    }

                    break;

                case 0:

                    System.out.println("Sistema encerrado.");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

}
