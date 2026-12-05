package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex33_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 double[] notas = {7.0, 8.0, 6.5, 9.0, 7.5, 8.0};
 double soma = 0;
 for (double nota : notas) {
 soma += nota;
 }
 double media = soma / notas.length;
 System.out.println("Media: " + media);
 }
}
