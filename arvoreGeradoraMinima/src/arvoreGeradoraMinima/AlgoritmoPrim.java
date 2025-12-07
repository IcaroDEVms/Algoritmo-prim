package arvoreGeradoraMinima;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class AlgoritmoPrim {
	private ArrayList<Integer> verticesAGM = new ArrayList<Integer>();
	private ArrayList<Aresta> arestasAGM = new ArrayList<Aresta>();
	private int matrizADJ[][];
	
	private boolean validarMatrizADJ(int matrizADJ[][]) {
		boolean valido = true;
		if(matrizADJ.length == matrizADJ[0].length) {
			for (int i = 0; i < matrizADJ.length; i++) {
					if(matrizADJ[i][i] != 0) {
						valido = false;
				}
			}
			return valido;
		}else
		return false;
	}
	
	public AlgoritmoPrim(int matrizADJ[][]) {
		if(validarMatrizADJ(matrizADJ)) {			
			this.matrizADJ = matrizADJ;
		}else {
			System.err.println("Insira uma matriz de um grafo dirigido!");
		}
	}
	
	public ArrayList<Aresta> gerarAGM(){
		int i = 1;
		verticesAGM.add(0);
		while(arestasAGM.size() < this.matrizADJ.length - 1) {
			System.out.println("iteração: "+i);
			if(matrizADJ!=null) {			
				Aresta menorAresta = escolherMenorArestaVizinha();
				verticesAGM.add(menorAresta.getVerticeB());
				arestasAGM.add(menorAresta);
			}
			i++;
		}
		return arestasAGM;
	}
	
	private Aresta escolherMenorArestaVizinha() {
		ArrayList<Aresta> arestasVizinhas = new ArrayList<Aresta>();
		for(Integer vertice : verticesAGM) {
			for (int i = 0; i < matrizADJ.length; i++) {
				if(!verticesAGM.contains(i) && matrizADJ[i][vertice]!=0) {
					arestasVizinhas.add(new Aresta(vertice, i, matrizADJ[i][vertice]));
				}
			}
		}
		/*
		 */
		System.out.println("Vertices AGM");
		for (Integer vertice : verticesAGM) {
			System.out.print(vertice+" ");
		}
		System.out.println();
		
		//imprime todas as arestas vizinhas da iteração (apenas para testes)
		System.out.println("Arestas vizinhas\nP A B");
		for (Aresta aresta : arestasVizinhas) {
			System.out.print(aresta.getPeso()+" ");
			System.out.print(aresta.getVerticeA()+" ");
			System.out.println(aresta.getVerticeB()+" ");
		}
		//imprime a menor aresta (apenas para testes)
		System.out.println("Menor aresta");
		Aresta menorAresta = Collections.min(arestasVizinhas, Comparator.comparingInt(Aresta::getPeso));
		System.out.print(menorAresta.getPeso()+" ");
		System.out.print(menorAresta.getVerticeA()+" ");
		System.out.println(menorAresta.getVerticeB()+" ");
		
		
		return Collections.min(arestasVizinhas, Comparator.comparingInt(Aresta::getPeso));
	}
}

