package Programando1.java;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class ConjuntoArvoresTreeSet {

    public static void main(String[] args){

        Set<String> listaNome = new TreeSet<>();
        listaNome.add("Oswaldo");
        listaNome.add("Gisele");
        listaNome.add("Giovanna");
        listaNome.add("Giulianna");

        Iterator<String> iterator = listaNome.iterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
