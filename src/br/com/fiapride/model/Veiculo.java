package br.com.fiapride.model;

public class Veiculo {



		// Atributos comentários:
		
		// Como falado na aula, ninguem fora desta classe consegue mexer nisso diretamente;  
		// Portanto alterado de public para private;
		// Alterado individuo para proprietario, como se fosse o vinculo em relacao ao carro;
		// Alterado de "pl" para placa para uma linguagem mais clara;
		// Alterado de ˜gas" para combustivel para uma linguagem mais clara;
		
		private String proprietario;
	    private String placa;
	    private double combustivel;

	    
	    public Veiculo(String nomeInicial, String placaInicial) {
	        this.proprietario = nomeInicial;
	        this.placa = placaInicial;
	        this.combustivel = 0.0;
	    }
	    
	    // Métodos Comentários:
	    // Aqui para declarar um metodo precisa ser mais claro, porque ele fala adicionar sem especificar o que, que no caso é a gasolina;
	    // Ficou extremamente confuso o que ele colocou como V, parece ou veiculo, variavel sei la;
	    // Aqui troquei ˜v"por litros;
	    
	    
	    // Métodos  
	    
	    // Achei muito ruim a maneira dele de chamar um metodo, faltou tudo basicamente, especificar a funçao, faltou palavras claras, faltou tudo;
	    // Péssimo aquele "v" sem especificar e chamar as operações chamando os devidos atributos, é volume?? é o veiculo? Ficou pessima a linguagem dele;
	    // Troquei ˜v" por litros, mais claro e simples;
	    // Para que nao tenha combustivel negativo, é melhor acrescentar o if/else;
	    // Portanto a funçao que era unica do estagiario acabou se transformando em duas;
	    
	    public void adicionarCombustivel(double litros) {
            if (litros > 0) {
                this.combustivel += litros;
            }
        }
	    	    

	    public void gastarCombustivel(double litros) {
            if (this.combustivel >= litros) {
                this.combustivel -= litros;
            } else {
                System.out.println("Combustível insuficiente!");
            }
        }

	    // Getters e Setters, assim será possível acessar dados com segurança
	    
	    // O que é set é para ser privado e o get é para ser publico
        private void setProprietario(String proprietario) {
            this.proprietario = proprietario;
        }	    

	    
        public String getProprietario() {
            return this.proprietario;
        }	    
	    
        public String getPlaca() {
            return this.placa;
        }

        public double getCombustivel() {
            return this.combustivel;
        }
        
        
    }


