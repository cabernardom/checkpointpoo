package br.com.fiapride.main; 

import br.com.fiapride.model.Veiculo; 

public class SistemaPrincipal {

    public static void main(String[] args) {
        
    	// Agora declarar a classe Depois de declarar o nome "Carlos" e a placa "ABC-1234" direto no Construtor;

    	Veiculo v1 = new Veiculo("Carlos", "ABC-1234");
        // O combustível já nasce em 0 no construtor, então não precisamos de setCombustivel(0);
        
        // Aqui entãp tem o exemplo de abastecer 50 litros;
        v1.adicionarCombustivel(50); 
        
        // Aqui é a tentativa de gastar 100 (O seu IF/ELSE no modelo vai barrar e avisar;
        v1.gastarCombustivel(100);  

        // Exibindo os dados usando os GETTERS (que são públicos)
        System.out.println("--- Dados do Veículo ---");
        System.out.println("Dono: " + v1.getProprietario());
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Saldo de Combustível: " + v1.getCombustivel() + " litros");
        
    }
}