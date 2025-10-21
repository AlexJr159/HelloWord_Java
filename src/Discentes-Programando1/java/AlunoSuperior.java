package Discentes.java;

public class AlunoSuperior extends Discentes.java.ModificadoresdeAcesso {

     public double getMedia() {
        return (getTeste() + getProva())/2;
    }
}
