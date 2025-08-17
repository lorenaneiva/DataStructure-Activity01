/*Arrays de múltiplas dimensões: Criar um vetor com 10 idades e exibir em tela as idades maiores
que 18 anos */
public class App {
    public static void main(String[] args) {
        int age[][] = {{16,14,21,18,17}, {12,22,10,7,60}}; 
        for(int i = 0; i<2; i++){
            for(int j = 0; j<5; j++){
                if (age[i][j]>18){
                    System.out.println(age[i][j]);
                }
                
            }
        }
    }
}
