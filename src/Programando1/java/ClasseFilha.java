package Programando1.java;

public class ClasseFilha {

    ClasseNeta classeNeta;

    public void executar () throws Exception{

        classeNeta = new ClasseNeta();
        classeNeta.executar();
    }
}
