/*Crie um programa que armazene as notas de 10 alunos
recebidas pelo usuário. O programa deve retornar a maior nota
em tela. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        double notes[] = new double[10];
        double highestGrade = 0;
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 10; i++){
            System.out.println("Enter a rating from 0 to 10: ");
            double note = sc.nextInt();
            if(note < 0 || note>10 ){
                System.out.println("Invalid number, try again");
            }else{
                notes[i] = note;
                if (i == 0 || notes[i] > highestGrade) {
                     highestGrade = note;
                }
            }
        }
        sc.close();
        System.out.println("The highest grade's: " + highestGrade);
    }
}
