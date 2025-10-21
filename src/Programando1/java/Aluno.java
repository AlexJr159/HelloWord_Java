package Programando1.java;

public class Aluno extends Pessoa{


    double teste, prova;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    double getMedia() {
        return (teste + prova)/2;
    }

}
