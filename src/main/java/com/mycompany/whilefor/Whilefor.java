/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.whilefor;


import java.util.Locale;
import java.util.Scanner;
public class Whilefor {

    public static void main(String[] args) {
    

 Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        int quantidadeNotas = 5;
        int aprovados = 0;
        int reprovados = 0;
        double media,  notas;
        double soma = 0.0;
        double maiorNota = -9999;
        double menorNota = 9999;


        for (int i = 1; i <= quantidadeNotas; i++) {
            System.out.print("Digite as notas dos alunos" + i + ":");
            notas = sc.nextDouble();
            
            soma += notas;

           if (notas > maiorNota){
               maiorNota = notas;

           } if (notas < menorNota){
               menorNota = notas;
            }

           if ( notas >=70){
               System.out.println("Aprovado");
               aprovados++;
           } else{
               System.out.println("Reprovado");
               reprovados++;
           }


        }
        sc.close();


        media = soma/ quantidadeNotas;
       
        System.out.println("Reprovados" + reprovados);
        
        System.out.println("\n---");
        System.out.println("Aprovados" + aprovados);
        System.out.println("\n---");
        System.out.printf("Maior nota %.2f" ,maiorNota);
        System.out.println("\n---");
        System.out.printf("Menor nota %.2f" , menorNota);
        System.out.println("\n---");
         System.out.printf("Media geral %.2f" , media);
    }

}

