package br.unipar.poo.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    private static final String URL =
            "jdbc:postgresql://localhost:3001/TrabalhoPOO";

    private static final String USUARIO =
            "postgres";

    private static final String SENHA =
            "0212";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                URL, USUARIO, SENHA);
    }
}
