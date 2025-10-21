package Programando1.java;

public class TratandoExcecoesPersonalizadas {

    public static void main(String args[]){
        try{

            throw new Exception("Minha Exceção");

        } catch (Exception exception){
            System.out.println("Ocorreu uma exceção");
            System.out.println(exception.getMessage());
        }
    }
}
