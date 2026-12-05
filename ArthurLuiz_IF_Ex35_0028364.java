package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex35_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 int[] valores = {2, 5, 8, 11, 14, 17, 20, 23, 26, 29};
 int quantidade = 0;
 for (int valor : valores) {
 if (valor % 2 == 0) quantidade++;
 }
 System.out.println("Quantidade de pares: " + quantidade);
 }
}
