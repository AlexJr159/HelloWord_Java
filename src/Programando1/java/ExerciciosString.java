package Programando1.java;

import java.util.Scanner;

public class ExerciciosString {

    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        String matricula, nome, situacao, turma;
        double teste, prova, media;

        System.out.println("Digite a turma: ");
        turma = teclado.next();

        // cada for um aluno.
        for (int i=0;i<=3;i++){
            System.out.println("Digite a matricula: ");
            matricula = teclado.next();
            System.out.println("Digite a nome: ");
            nome = teclado.next();
            System.out.println("Digite o teste: ");
            teste = teclado.nextDouble();
            System.out.println("Digite a prova: ");
            prova = teclado.nextDouble();
            media = (teste + prova)/2;
            System.out.println("Matricula: " + matricula);
            System.out.println("Nome: " + nome);
            System.out.println("Media: " + media);

        }
    }
}
