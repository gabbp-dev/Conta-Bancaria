package Conta;
import java.util.Locale;
import java.util.Scanner;
public class ContaBanco {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Digite seu usuário: ");
        int numero = scanner.nextInt();
        System.out.println("Digite sua agência: ");
    String agencia = scanner.next();
        System.out.println("Digite seu nome: ");
    String nome = scanner.next();
        System.out.println("Digite seu saldo: ");
    double saldo = scanner.nextDouble();
        System.out.println("Olá " + nome + ", obrigado por criar uma conta em nosso banco");
        System.out.println(" sua agência é : " + agencia + ", conta: " + numero + ", e seu saldo de R$" +  saldo + " já está disponível para saque");
    }
}
