package Programando1.java;

public class MetodosClasseString {

    public static void main(String[] args){

        String nome = "Oswaldo";
        String nomeGuerra = "Oswaldo";
        String sobreNome = new String("Oswaldo");

        if (nome.equals(nomeGuerra)) //Para comparar o conteúdo, utilize o método equals().
            System.out.println("Nomes iguais");
        else
            System.out.println("Nomes diferentes");

        if(nome.equals(sobreNome))
            System.out.println("Nomes iguais");
        else
            System.out.println("Nomes diferentes");
    }
}
