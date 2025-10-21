package Programando1.java;

import java.util.HashMap;

public class HashMapEx {

    public static void main(String[] args){

        HashMap<Integer, String> linguagensProgramacao = new HashMap<>();
        linguagensProgramacao.put(1, "C++");
        linguagensProgramacao.put(2, "Java");
        linguagensProgramacao.put(3, "Cobol");
        System.out.println("Conteúdo do HashMap: " + linguagensProgramacao);

        String valor = linguagensProgramacao.get(2);
        System.out.println("Elemento da chave 2: " + valor);
    }
}
