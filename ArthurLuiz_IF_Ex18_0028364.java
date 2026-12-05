package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex18_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 java.util.Scanner entrada = new java.util.Scanner(System.in);
 String senha = "";
 while (!senha.equals("abc123")) {
 System.out.print("Digite a senha: ");
 senha = entrada.nextLine();
 }
 System.out.println("Acesso liberado.");
 entrada.close();
 }
}
