import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double saldo = 2000;
        int opcao = 0;
        double tranferencia = 0;
        double recebimento = 0;

        System.out.println("=======================================");
        System.out.println("Nome:              Lucca     " );
        System.out.println("Tipo de Conta:     Corrente             ");
        System.out.println("Saldo:             " + saldo );
        System.out.println("=======================================");
        System.out.println(" 1 - VER SALDO ");
        System.out.println(" 2 - TRANFERIR ");
        System.out.println(" 3 - RECEBER");
        System.out.println(" 4 - SAIR");
        while (opcao!= 4) {
            System.out.print("DIGITE UMA DAS OPÇÕES: ");
            opcao = ler.nextInt();

            if (opcao == 1) {
                System.out.println("O SALDO ATUAL É: " + saldo);

            }else if (opcao == 2){
                System.out.print("QUANTO DESEJA TRANSFERIR?: ");
                tranferencia = ler.nextDouble();
                saldo = saldo - tranferencia;
                System.out.println("SALDO ATUALIZADO: " + saldo);

            }else if (opcao == 3) {
                System.out.print("QUAL VALOR A RECEBER?: ");
                recebimento = ler.nextDouble();
                saldo += recebimento;
                System.out.println("SALDO ATUALIZADO: "+ saldo);

            }else if (opcao == 4 ) {
                System.out.println("FINALIZANDO ... VOLTE SEMPRE!!");

            }else {
                System.out.println("NUMERO INVALIDO! DIGITE NOVAMENTE...");
            }
        }
    }
}