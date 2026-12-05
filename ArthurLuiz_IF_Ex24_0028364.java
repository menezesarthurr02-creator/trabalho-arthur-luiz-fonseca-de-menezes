package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex24_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 java.util.Scanner entrada = new java.util.Scanner(System.in);
 int numero;
 do {
 System.out.print("Digite um numero positivo: ");
 numero = entrada.nextInt();
 } while (numero <= 0);
 System.out.println("Valor valido: " + numero);
 entrada.close();
 }
}
