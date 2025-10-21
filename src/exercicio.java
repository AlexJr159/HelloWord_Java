public class exercicio {
    public static void main (String [] args){
            // Declaração de variáveis primitivas

            int numero = 10;

            double preco = 20.50;

            boolean ativo = true;



            // Estrutura de controle de fluxo (if-else)

            if (numero > 5) {

                System.out.println("O número é maior que 5.");

            } else {

                System.out.println("O número é 5 ou menor.");

            }



            // Estrutura de repetição (for loop)

            for (int i = 0; i < 5; i++) {

                System.out.println("Iteração número: " + i);

            }



            // Tratamento de exceção

            try {

                int resultado = numero / 0; // Provocando uma exceção (divisão por zero)

                System.out.println("Resultado: " + resultado);

            } catch (ArithmeticException e) {

                System.out.println("Erro: Divisão por zero não é permitida.");

            }



            // Manipulação de array (vetor)

            int[] numeros = {1, 2, 3, 4, 5};

            for (int n : numeros) {

                System.out.println("Número do array: " + n);

            }



            // Exemplo de matriz (array bidimensional)

            int[][] matriz = {

                    {1, 2, 3},

                    {4, 5, 6},

                    {7, 8, 9}

            };



            // Imprimindo a matriz

            for (int i = 0; i < matriz.length; i++) {

                for (int j = 0; j < matriz[i].length; j++) {

                    System.out.print(matriz[i][j] + " ");

                }

                System.out.println();

            }

        }
}
