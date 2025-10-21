package funcoes;

public class PassagemDeParametros {

    // Metodo que tenta modificar um valor primitivo (passagem por valor)
    public static void modificaValor(int numero) {
        numero = numero * 2; // Esta afeterá a variável original
        System.out.println("Dentro do método (valor primitivo): " + numero);
    }

    // Metodo que modifica um objeto ( passagem por referência)
    public static void modificadorObjeto(Pessoa pessoa) {
        pessoa.nome = "João"; // Modificar o estado do objeto, oque será refletido fora do metodo
    }

    // Metodo que tenta reatribuir uma referência (não afeta a referência original)
    public static void reatribuirObjeto(Pessoa pessoa) {
        pessoa = new Pessoa(); // Tenta criar um novo objeto, nas não afeta a referência original
        pessoa.nome = "Maria"; // Este nome não será refletido fora do metodo
    }

    public static void main(String[] args) {
        // Passagem por valor (primitivo)
        int numero = 10;
        System.out.println("Antes do método (valor primitivo): " + numero);
        modificaValor(numero);
        System.out.println("Depois do método (valor primitivo): " + numero);

        // Passagem por referência (objetos)
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Carlos";
        System.out.println("\nAntes do método (objeto): " + pessoa.nome);
        modificadorObjeto(pessoa);
        System.out.println("Depois do método (objeto): " + pessoa.nome);

        //Tentativa de reatribuição de referência
        reatribuirObjeto(pessoa);
        System.out.println("Após tentar reatribuir (objeto): " + pessoa.nome);

    }
}

// Classe simples para exemplo de objeto
class Pessoa {
    String nome;
}
