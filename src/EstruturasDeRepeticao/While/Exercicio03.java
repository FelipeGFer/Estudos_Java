package EstruturasDeRepeticao.While;
import javax.xml.transform.Source;
import java.util.*;


public class Exercicio03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int Alcool = 0;
        int Gas = 0;
        int Diesel = 0;
        int option = 0;

        System.out.println("Welcome to The Gas Station!!");
        System.out.println("1 - Alcool");
        System.out.println("2 - Gas");
        System.out.println("3 - Diesel");
        System.out.println("4 - Exit");


        while (option != 4) {

            System.out.println("Select an option: ");
            option = sc.nextInt();

            switch(option){
                case 1:
                    System.out.println("Option 1 selected: Alcool");
                    Alcool += 1;
                    break;
                case 2:
                    System.out.println("Option 2 selected: Gas");
                    Gas += 1;
                    break;
                case 3:
                    System.out.println("Option 3 selected: Diesel");
                    Diesel += 1;
                    break;

                case 4:
                    System.out.println("Thank you!!!");
                    System.out.println("Alcool: " + Alcool);
                    System.out.println("Gas: " + Gas);
                    System.out.println("Diesel: " + Diesel);
                    break;
                default:
                    System.out.println("Unavailable option, select again!");
                    break;
            }

        }
        sc.close();
    }
}
