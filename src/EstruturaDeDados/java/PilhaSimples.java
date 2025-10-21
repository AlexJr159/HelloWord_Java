package EstruturaDeDados.java;

import java.util.Stack;

public class PilhaSimples {

    public static void main(String[] args) {
        simularPilha();
    }

    public static void simularPilha() {
        int capacidade = 3;
        int[] pilha = new int[capacidade];
        int topo = -1;

        // Empilhar: 5
        if (topo < capacidade - 1) {
            topo++;
            pilha[topo] = 5;
            System.out.println("Empilhado: 5");
        } else {
            System.out.println("Pilha cheia!");
        }

        // Empilhar: 8
        if (topo < capacidade - 1) {
            topo++;
            pilha[topo] = 8;
            System.out.println("Empilhado: 8");
        } else {
            System.out.println("Pilha cheia!");
        }

        // Empilhar: 4
        if (topo < capacidade - 1) {
            topo++;
            pilha[topo] = 4;
            System.out.println("Empilhado: 4");
        } else {
            System.out.println("Pilha cheia!");
        }

        // Empilhar: 7 (vai exceder a capacidade)
        if (topo < capacidade - 1) {
            topo++;
            pilha[topo] = 7;
            System.out.println("Empilhado: 7");
        } else {
            System.out.println("Pilha cheia!");
        }

        // Desempilhar (1ª vez)
        if (topo >= 0) {
            System.out.println("Desempilhado: " + pilha[topo]);
            topo--;
        } else {
            System.out.println("Pilha vazia!");
        }

        // Desempilhar (2ª vez)
        if (topo >= 0) {
            System.out.println("Desempilhado: " + pilha[topo]);
            topo--;
        } else {
            System.out.println("Pilha vazia!");
        }

        // Consultar o topo
        if (topo >= 0) {
            System.out.println("Topo da pilha: " + pilha[topo]);
        } else {
            System.out.println("Pilha vazia!");
        }

        // Desempilhar (3ª vez)
        if (topo >= 0) {
            System.out.println("Desempilhado: " + pilha[topo]);
            topo--;
        } else {
            System.out.println("Pilha vazia!");
        }

        // Desempilhar (4ª vez) — agora está vazia
        if (topo >= 0) {
            System.out.println("Desempilhado: " + pilha[topo]);
            topo--;
        } else {
            System.out.println("Pilha vazia!");
        }
    }
}