/***
 * @author prof.vitoralves
 * Utilizar um Arrylist<String> para armazenar produtos
 * Adione via código ao menos 8 produtos
 * O Programa deve:
 * - Exibir todos os produdutos numerados
 * - Remover um produto específico
 * - Verificar se um produto existe na lista
 * - Ordenar os produtos de forma alfabética 
 * - Exibir a lista no final ordenada 
*/

import java.util.ArrayList;
import java.util.Collections;

public class Produtos {
    public static void main(String[] args) {

        ArrayList<String> produtos = new ArrayList<>();

        // inserção dos produtos
        produtos.add("Teclado");
        produtos.add("Mouse");
        produtos.add("Monitor");
        produtos.add("Notebook");
        produtos.add("Impressora");
        produtos.add("HD Externo");
        produtos.add("Caoxa de som");
        produtos.add("Webcam");

        // Exibição da lista numera de produtos        
        System.out.println("Lista original: ");
        for (int i = 0; i < produtos.size(); i++) {
         System.out.println((i+1) +" - "+produtos.get(i));
        }

        // Remover um produto da lista        
        produtos.remove("Impressora");

        // Exibição da lista numerda de produtos
        System.out.println("Lista apos remoção de um produto");
        for (int i = 0; i < produtos.size(); i++){
            System.out.println((i+1) +" - "+produtos.get(i));
        }

        // Checar se o produto está na lista
        String busca = "Cartucho";
        if (produtos.contains(busca)){
            System.out.println("O produto"  + busca + " Está na lista");
        } 
        else {
            System.out.println("O produto " + busca + " nao estar na lista");
        }
        
        // Ordenar a lista por ordem alfabética 
        Collections.sort(produtos);
        System.out.println("Lista de Pdoudos em ordem alfabetica: ");
        for(String produto : produtos){
            System.out.println(produto);
        }
    }
}
