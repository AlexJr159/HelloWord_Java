package Programando1.java;

public class TrabalhandocomStrings2 {

    public static void main(String[] args){

        String nome = "Oswaldo";
        String nomeGuerra = "Oswaldo";
        String sobrenome = new String("Oswaldo");

        if (nome==nomeGuerra)
            System.out.println("Nomes iguais");
        else
            System.out.println("Nomes diferentes");

        if(nome==sobrenome)
            System.out.println("Nomes iguais");
        else
            System.out.println("Nomes diferentes");
    }
}
