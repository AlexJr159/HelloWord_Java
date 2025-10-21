package Programando1.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class pensarresponder {
    public static void main(String[] args){

        List<Integer> listaNumeros = new ArrayList<>();
        listaNumeros.add(3);
        listaNumeros.add(7);
        listaNumeros.add(8);
        listaNumeros.add(6);

        for (Integer nome: listaNumeros){
            System.out.println(nome);
        }

        int soma = 0;
        Iterator<Integer> iterator = listaNumeros.iterator();
        while (iterator.hasNext()){
            soma += iterator.next();
        }
        System.out.println("Soma total: " + soma);

    }
}
