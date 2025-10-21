package Discentes.java;

public class Principal1 {

    public static void main (String[] args){

        Discentes.java.AlunoSuperior aluno = new Discentes.java.AlunoSuperior();


        aluno.setNome("Oswaldo");

        aluno.setTeste(9);

        aluno.setProva(10);

        System.out.println(aluno.getMedia());
    }
}
