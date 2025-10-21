package EstruturaDeDados.java;
// Ordenação Bolha
public class BubbleSort {
    public static void main (String[] args){
        int [] numeros = {26, 47, 38, 11, 95};
        int [] ordenados = Bolha(numeros);

        for (int num: ordenados){
            System.out.print(num + " ");
        }
    }
        public static int[] Bolha ( int numeros[]){
            final int n = numeros.length;
            int aux;

            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (numeros[j] > numeros[j + 1]) {
                        aux = numeros[j];
                        numeros[j] = numeros[j + 1];
                        numeros[j + 1] = aux;
                    }
                }
            }
            return numeros;
        }
    }

