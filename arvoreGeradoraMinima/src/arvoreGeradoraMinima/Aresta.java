package arvoreGeradoraMinima;

public class Aresta {
	private int verticeA;
	private int verticeB;
	private int peso; 
	
	public Aresta(int verticeA, int verticeB, int peso) {
		this.verticeA = verticeA;
		this.verticeB = verticeB;
		this.peso = peso;
	}
	
	public int getVerticeA() {
		return verticeA;
	}
	
	public int getVerticeB() {
		return verticeB;
	}
	
	public int getPeso() {
		return peso;
	}
}
