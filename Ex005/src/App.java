/*Arrays de múltiplas dimensões: Criar um vetor com 4 notas e exibir em tela a média aritmética
das notas */
public class App {
    public static void main(String[] args) {
        double notes[][] = {{9.6, 7.5}, {6.9, 10}};
        double sum = 0;
        int total = 0;
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                sum += notes[i][j];
            }
            total += notes[i].length;
        }
        System.out.println("the arithmetic mean is: " + sum/total);
    }
    
}
