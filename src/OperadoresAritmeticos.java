public class OperadoresAritmeticos {

    public static void main(String[] args) {

        int x = 15;
        int y = 5;

        int soma = x + y;  //Adição
        System.out.println("Soma: " + soma);

        int  subtração = x - y;  // Subtração
        System.out.println("Subtração: " + subtração);

        int  multiplicação = x * y;  // Multiplicação
        System.out.println("Multiplicação: " + multiplicação);

        int  divisão = x / y;  // Divisão
        System.out.println("Divisão: " + divisão);

        int  modulo = x % y;  // Modulo
        System.out.println("Modulo: " + modulo);

        // Operadores de Incremento e Decremento
        int incremento = 10;
        int decremento = 10;

        incremento++; // Incremento (incrementa em 1)
        System.out.println("Valor após incremento: " + incremento);

        decremento--; // Decremento (subtrai 1)
        System.out.println("Valor após decremento: " + decremento);

        int exponencial = x * 2;
        System.out.println("Valor após exponencial.: " + exponencial);
    }
}
