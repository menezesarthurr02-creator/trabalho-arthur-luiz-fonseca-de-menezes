package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex23_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 java.util.Scanner entrada = new java.util.Scanner(System.in);
 int opcao;
 do {
 System.out.println("1 - Cadastrar | 2 - Consultar | 3 - Sair");
 System.out.print("Opcao: ");
 opcao = entrada.nextInt();
 if (opcao == 1) System.out.println("Cadastro selecionado.");
 else if (opcao == 2) System.out.println("Consulta selecionada.");
 } while (opcao != 3);
 System.out.println("Programa encerrado.");
 entrada.close();
 }
}
