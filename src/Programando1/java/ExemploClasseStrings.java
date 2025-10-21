package Programando1.java;

import java.util.Locale;

public class ExemploClasseStrings {

    public static void main(String[] args){

        String nome = "Oswaldo Borges";

        System.out.println(nome);

        System.out.println(nome.length()); //mostra o numero de caracteres
        System.out.println(nome.toLowerCase()); //transformar tudo em minusculo
        System.out.println(nome.toUpperCase()); //transformar tudo em maiusculo
        System.out.println(nome.charAt(2)); //Caracter definido na posição. Sempre começa 0,1,2... ex: psoiçao 2 o: w
        System.out.println(nome.isEmpty()); //Está vazio? Não = false, pois esta escrito Oswaldo borges.
        System.out.println(nome.indexOf("al")); //indice do 'al': esta na posição 3
        System.out.println(nome.contains("al")); //Tem a string 'al' no nome: true
        System.out.println(nome.concat("Peres")); //estou juntando o "Peres" resultado: Oswaldo BorgesPeres
        System.out.println(nome.equals("oswaldo borges")); //Nome informado é igual o da string? false
        System.out.println(nome.equalsIgnoreCase("oswaldo borges")); //Esta ignorando, considera tudo minusculo: true
    }
}
