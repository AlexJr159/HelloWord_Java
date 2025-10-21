package Programando1.java;

public class instruçãoLoopWhile {

    public static void main (String[] args){

        /* Looping, ou instrução de repetição, permite repetir
        parte ou todo o código, um número finito ou infinito de vezes.*/
        int numero = 9;

        while (numero <= 5) {

            System.out.println(numero);
            numero++;

        }
        // doWhile : Primeiro voce ve o menu para depois decidir
         do {

            System.out.println(numero);
            numero++;

        }while (numero <= 5);


    }
}
