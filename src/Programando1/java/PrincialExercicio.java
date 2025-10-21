package Programando1.java;

// Operadores de incremnto e decremento

import java.util.Scanner;

public class PrincialExercicio {

    public static void main(String[] args){

        double nota1 = 9.0;
        double nota2 = 10;

        double media;

        media = (nota1 + nota2) /2;

        System.out.println(media);


        int valor;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um valor: ");
        valor = teclado.nextInt();


        System.out.println(valor/2);
        System.out.println(valor%2);  /*resto da divisão*/

        int num1, num2;

        num1 = 6;
        num2 = 6;

        System.out.println(num1);  /*antes*/
        System.out.println(num2);

    //    num1++; // num1 = num1 + 1;
      //  ++num2; // num2 = num2 + 1;

        //System.out.println(num1++);
        System.out.println(num1);/*depois*/
        num1++;

        System.out.println(num1);

        //System.out.println(++num2);
        num2++;
        System.out.println(num2);

      //  System.out.println(num1++);
       // System.out.println(++num2);

        System.out.println(++num1 - num2++);


        }
    }
