/* Autor professor Vitor Alves Turma Sala 101
* Criar ArryList<string> para amarxenar nome
* Adicionar N nomes nessa lista (N indicado pelo usuário)
* Exibir: 
* - Todos os nomes cadastrados
* - Quantos nomes foram cadastrados
* - O primeiro e ultimo elemento da lista
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Cadastro {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Entrada do número de pessoas  a serem cadastradas
        System.out.println("Digite número de pessoas: ");
        int N = entrada.nextInt();
        entrada.nextLine();

        //  Definição do arranjo nomes
        ArrayList<String> nomes = new ArrayList<>();
        
        // Cadastro 
        for (int i = 0; i < N; i++){
            System.out.println("Digite o " + (i+1) + "ª Cadastro ");
            String cadastro = entrada.nextLine();
            nomes.add(cadastro);
        }

        //Exibiçãodos cadstros 
        for (String nome : nomes){
            System.out.println(nome);
        }
        //Exibição do número de cadstros
        System.out.println("Número de cadastrados: " + nomes.size());
        //Primeiro cadastro
        System.out.println("Primeiro cadastro: " + nomes.get(0));
        // Ultimo cadstro
        System.out.println("Utimo cadastro: "+ nomes.get(nomes.size()-1));

        entrada.close();

    }
}
