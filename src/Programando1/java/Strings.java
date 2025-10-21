package Programando1.java;

import java.util.Scanner;

public class Strings {

    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        /* Strings são cadeias de caracteres representadas entre aspas,
         que podem ser usadas para armazenar e manipular texto em Java. */
        String nome;

        System.out.println("Digite o seu nome: ");
        nome = teclado.next();

        System.out.println("Professor " + nome);
    }
}
