/*Crie um programa com um vetor de 10 elementos inteiros. Exibir
em tela os valores pares */

public class App {
    public static void main(String[] args) {
        int nums[] = {15,30,45,60,75,90,105,120,135,150};
        System.out.println("even numbers: ");
        for(int i = 0; i < 10; i++){
            if (nums[i] % 2 == 0) {
                System.out.println(nums[i]);
            }
        }
    }
}
