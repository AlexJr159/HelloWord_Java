package Programando1.java;

public class IntroduçãoSwitch {

    public static void main (String[] args){

        int numero = 1;
         /*A instrução SWITCH é utilizada para tomar decisões em programação, similar ao IF, mas trabalha com valores
        pontuais em vez de condições. Ela testa um valor em diferentes "cases" e executa o código correspondente
        ao caso que coincide.
        */
        switch (numero){

            case 1:
            case 2:
                System.out.println("Você digitou 1 ou 2");
                break;
            case 3:
                System.out.println("Você digitou 3");

            /* A palavra-chave "default" dentro de um bloco SWITCH define
             um bloco de código a ser executado caso nenhum dos "cases" anteriores seja correspondente
             ao valor testado. Isso permite tratar valores não previstos nos "cases".
             */
            default:
                System.out.println("Você digitou um valor invalido");
        }
    }
}
