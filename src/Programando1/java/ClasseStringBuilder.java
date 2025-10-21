package Programando1.java;

public class ClasseStringBuilder {

    public static void main(String[] args){

        String nome = "Oswaldo";
        String sobreNome = "Borges";
        String nomeCompleto = nome + sobreNome;
        String nomeComBuffer;

        StringBuilder buffer = new StringBuilder();

        buffer.append(nome);
        buffer.append(sobreNome);

        nomeComBuffer = buffer.toString(); // vai receber o que esta no buffer de uma vez só

        System.out.println(nomeCompleto);
        System.out.println(nomeComBuffer);
    }
    /* StringBuilder é uma alternativa ao StringBuffer, mas não é thread-safe,
     permitindo acesso simultâneo por múltiplas threads. Isso pode levar a problemas
     de concorrência, pois diferentes threads podem modificar a mesma instância de StringBuilder ao mesmo tempo.

     A implementação do StringBuilder é simples e semelhante à do StringBuffer.
     A principal diferença é que, ao usar StringBuilder, não há necessidade de sincronização entre threads,
     pois não há proteção contra acesso simultâneo, ao contrário do StringBuffer.
     */
}
