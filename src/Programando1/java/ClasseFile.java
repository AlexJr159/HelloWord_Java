package Programando1.java;

import java.io.File;
import java.util.Scanner;

public class ClasseFile {

    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.printf("Digete o nome do arquivo com seu path:\n");
        String nome = teclado.next();

        File objFile = new File(nome);
        if (objFile.exists()){
            System.out.println("Nome do arquivo: " + objFile.getName());
            System.out.println("Tamanho do Arquivo: " + objFile.length());
        }
        else System.out.println("Arquivo inexistente");
    }
}
