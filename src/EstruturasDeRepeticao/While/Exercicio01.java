package EstruturasDeRepeticao.While;

import java.util.Scanner;

public class Exercicio01 {
    public static void main (String[] args){
        Scanner leitor = new Scanner(System.in);

        String senha = "2002";

//        System.out.println("Digite a sua senha: ");
//        String senhaInput = leitor.nextLine();

//        if (senhaInput.equals(senha)) {
//            System.out.println("Bem vindo de volta!!");
//        }else {
//            int tentativas = 0;
//            while (!senhaInput.equals(senha)) {
//                tentativas++;
//                if (tentativas < 3) {
//                    System.out.println("Senha incorreta! Tente novamente");
//                    System.out.println("Digite a sua senha: ");
//                    senhaInput = leitor.nextLine();
//
//                } else {
//                    System.out.println("Tentaivas excedidas!! Bloqueado!!!!!!!!!!!!!");
//                    break;
//                }
//                if (senhaInput.equals(senha)) {
//                    System.out.println("Bem vindo de volta!!");
//                }
//            }
//        }
//

        int tentativas = 3;
        while(tentativas != 0){
            System.out.println("Digite a sua senha: ");
            String senhaInput = leitor.nextLine();

            if (!senhaInput.equals(senha)) {
                tentativas--;
                if (tentativas == 0){
                    System.out.println("Bloqueado");
                }else {
                    System.out.println("Senha incorreta! Tente novamente");
                }
            }else{
                System.out.println("Bem vindo de volta!!");
                break;
            }
        }




        leitor.close();
    }
}
