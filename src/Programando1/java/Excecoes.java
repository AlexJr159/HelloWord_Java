package Programando1.java;

import java.util.Scanner;

public class Excecoes {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Integer dividendo = scanner.nextInt();
        Integer divisor = scanner.nextInt();

        try{
            Integer quociente = dividendo / divisor;
            System.out.println("Resultado: " + quociente);
        }catch (Exception e){
            System.out.println("Causa: " + e.getCause());
            System.out.println("Mensagem: " + e.getMessage());
            System.out.println("Tipo de Execução: " + e.getClass());
            System.out.println("Ops! Não é possível obter o resultado!");
        }
    }
}
