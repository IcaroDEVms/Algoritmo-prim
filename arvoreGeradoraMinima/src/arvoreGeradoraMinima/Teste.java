package arvoreGeradoraMinima;

import java.util.ArrayList;

public class Teste {
	public static void main(String[] args) {
		int matriz[][] = {
			    // 0   1   2   3   4   5   6   7   8   9
			    {  0,  4,  0,  0,  0,  0,  0,  8,  0,  0 },  // Vértice 0
			    {  4,  0,  8,  0,  0,  0,  0, 11,  0,  0 },  // Vértice 1
			    {  0,  8,  0,  7,  0,  4,  0,  0,  2,  0 },  // Vértice 2
			    {  0,  0,  7,  0,  9, 14,  0,  0,  0,  0 },  // Vértice 3
			    {  0,  0,  0,  9,  0, 10,  0,  0,  0,  0 },  // Vértice 4
			    {  0,  0,  4, 14, 10,  0,  2,  0,  0,  0 },  // Vértice 5
			    {  0,  0,  0,  0,  0,  2,  0,  1,  6,  0 },  // Vértice 6
			    {  8, 11,  0,  0,  0,  0,  1,  0,  7,  0 },  // Vértice 7
			    {  0,  0,  2,  0,  0,  0,  6,  7,  0,  3 },  // Vértice 8
			    {  0,  0,  0,  0,  0,  0,  0,  0,  3,  0 }   // Vértice 9
			};
		
		AlgoritmoPrim prim = new AlgoritmoPrim(matriz);
		ArrayList<Aresta> arestasAGM = prim.gerarAGM();
		System.out.println("Arestas da AGM");
		for (Aresta aresta : arestasAGM) {
			System.out.print(aresta.getPeso()+" ");
			System.out.print(aresta.getVerticeA()+" ");
			System.out.println(aresta.getVerticeB()+" ");
		}
	}
}
