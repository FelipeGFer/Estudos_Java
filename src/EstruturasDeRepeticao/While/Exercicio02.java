package EstruturasDeRepeticao.While;

import java.util.Scanner;

public class Exercicio02 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);

        boolean nulo = false;
        int x, y;

        while(!nulo) {

            System.out.println("Digite a coordenada X: ");
            x = sc.nextInt();
            System.out.println("Digite a coordenada Y: ");
            y = sc.nextInt();

                if (x == 0 || y == 0) {
                    nulo = true;
                    try {
                    System.out.println("Coordenada Nula detectada, encerrando...");
                    Thread.sleep(1000);
                    }catch (InterruptedException e) {
                        System.out.println("Algo deu errado");
                        Thread.currentThread().interrupt();
                    }
                } else if (x > 0 && y > 0) {
                    System.out.println("Primeiro quadrante");
                } else if (x < 0 && y > 0) {
                    System.out.println("Segundo quadrante");
                } else if (x < 0 && y < 0) {
                    System.out.println("Terceiro quadrante");
                } else {
                    System.out.println("Quarto quadrante");
                }
                System.out.println("Coordenadas: ");
                System.out.println("X: " + x + " Y: " + y);


        }
        sc.close();
    }

}
