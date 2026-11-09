package EstruturasDeRepeticao.While;

import java.util.Scanner;

public class While {
    public static void main (String[] args){
// É uma estrutura de contrle que repete um bloco de comando euqnto uma condição é verdadeira
//  Usar quando n'ao se sabe previamente a quantiade de reppetições que sera realizadas

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        int soma = 0;
        while (x != 0){
            soma += x;
            System.out.println("Digite um numero: ");
            x = sc.nextInt();
        }

        if (soma == 0){
            System.out.println(x);
        }else{
            System.out.println(soma);
        }

        sc.close();

    }
}
