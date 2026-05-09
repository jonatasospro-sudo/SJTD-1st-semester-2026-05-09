/*
Utilize um ArryList<Double> para armazenar notas de N alunos
Permitir a entradas das N notas 
Calcular:
- a média da turma 
- a maior nota
- a menor nota
- quantas notas estão acima da média 
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Entrada notas
        System.out.println("Digite o número nota: ");
        int N = entrada.nextInt();
        entrada.nextLine();

        //  Definição do arranjo notas
        ArrayList<Double> notas = new ArrayList<>();

        // Entrada de notas
        for (int i = 0; i < N; i++){
            System.out.println("Digite o " + (i+1) + "ª Nota ");
            double nota = entrada.nextDouble();
            notas.add(nota);
        }

        // Cáculo da média das notas
        double soma = 0;
        double menor = notas.get(0);
        double maior = notas.get(0);
        //Exibiçãodos todas as notas
        for (double nota : notas){
           soma += nota;
           if(nota < menor){
            menor = nota;        
           } 
           if (nota > maior){
            maior = nota;
           }
        } 

        // Exibição da média da turma
        double media = soma / notas.size();
        System.out.println("Média da rutma = " + media);    
        // Exibição da  maior nota
        System.out.println("Maior nota = " + maior);
        //Exibição da menor nota 
        System.out.println("Menor nota = " + menor);

        // Quantas notas acima da média?
        int maior_media = 0;
        for (double nota : notas){
            if (nota > media){
                maior_media += 1;
            }
            System.out.println("Notas Acima da media = " + maior_media);
        }



        entrada.close();

    }
    
}
