package Programando1.java;
// rodar no database, mas e pago
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class EscritadedadosBancodedados {

    public static void main(String[] args){

        final String usuario = "postgres";
        final String senha = "aluno123";
        final String url = "jdbc:postgresql://localhost:5432/postgres";
        final String instrucao_insert = "INSERT INTO PESSOAS(id, nome) VALUES";
        final String driverBanco = "org.postrgresql.Driver";

        try {

            Class.forName(driverBanco);
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            PreparedStatement preparedStatement = conexao.prepareStatement(instrucao_insert);
            preparedStatement.setInt(1, 30);
            preparedStatement.setString(2, "Jubiscleuza");

            preparedStatement.executeUpdate();

            System.out.println("inclusão realizada com sucesso");
        }catch (Exception exception){
            exception.printStackTrace();
        }
    }
}
