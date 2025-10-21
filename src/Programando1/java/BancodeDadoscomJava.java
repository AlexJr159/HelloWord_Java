package Programando1.java;

import java.sql.Connection;
import java.sql.DriverManager;

public class BancodeDadoscomJava {

    // database e pago, pesquise para aprender

    public static void main(String[] args){

        final String usuario = "postgres";
        final String senha = "aluno123";
        final String url = "jdbc:postgresql://localhost:5432/postgres";
        final String driverBanco = "org.postgresql.Driver";

        try {

            Class.forName(driverBanco);
            Connection conexao = DriverManager.getConnection(url, usuario, senha);

            System.out.println("Conexão realizada com sucesso");
        }catch (Exception exception){
            System.out.println("Erro na conexão com o Banco de dados");
        }
    }
}