package Programando1.java;

public class IntruçõesIf {

    public static void main(String[] args) {

        int valor = 9;

        // A instrução IF em Java permite executar blocos de código específicos com base em uma condição.
        // Se a condição for verdadeira, o código dentro do bloco IF é executado.
        // Caso contrário, o bloco IF é ignorado, e o programa continua a execução a partir da linha seguinte
        if (valor == 8) {
            System.out.println("Valor = 8");
          /*  System.out.println("Gostou?");
        }
        else {
            System.out.println("Valor <> 8");
        }*/
        }else
            if (valor > 8) {
                System.out.println("Valor > 8");
            } else {
                System.out.println("Valor < 8");
            }

        }
    }
