package Programando1.java;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoHashSet {

    public static void main(String[] args){

        Set<String> listaNome = new HashSet<>();
        listaNome.add("Oswaldo");
        listaNome.add("Gisele");
        listaNome.add("Giovanna");
        listaNome.add("Giulianna");
        listaNome.add("Oswaldo");

        for (String nome : listaNome){
            System.out.println(nome);
        }
    }
}
