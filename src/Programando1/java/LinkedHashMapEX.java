package Programando1.java;

import java.util.LinkedHashMap;

public class LinkedHashMapEX {

    public static void main(String[] args){

        LinkedHashMap<String, String> listaNomes = new LinkedHashMap<>();
        listaNomes.put("vava", "Oswaldo");
        listaNomes.put("gisa", "Gisele");
        listaNomes.put("gigi", "Giovanna");
        listaNomes.put("giugiu", "Giulianna");

        System.out.println("LinkedHashMap1: " + listaNomes);

        // Creating a LinkedHashMap from other LinkedHashMap
        LinkedHashMap<String, String> novaListaNomes = new LinkedHashMap<>(listaNomes);
        novaListaNomes.put("Jubis", "jujuba");
        System.out.println("LinkedHashMap2: " + novaListaNomes);


    }
}
