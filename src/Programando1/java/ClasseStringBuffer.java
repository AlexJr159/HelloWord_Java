package Programando1.java;

public class ClasseStringBuffer {

    public static void main(String[] args){

        String nome = "Oswaldo";
        String sobreNome = "Borges";
        String nomeCompleto = nome + sobreNome;
        String nomeComBuffer;


        StringBuffer buffer = new StringBuffer();

        buffer.append(nome);
        buffer.append(sobreNome);

        nomeComBuffer = buffer.toString(); // vai receber o que esta no buffer de uma vez só

        System.out.println(nomeCompleto);
        System.out.println(nomeComBuffer);
    }
}
