package projeto1arthurluiz;
public class ArthurLuiz_IF_Ex11_0028364 {
 public static void main(String[] args) {
 System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");
 char operacao = '+';
 double a = 12, b = 4;
 switch (operacao) {
 case '+': System.out.println("Resultado: " + (a + b)); break;
 case '-': System.out.println("Resultado: " + (a - b)); break;
 case '*': System.out.println("Resultado: " + (a * b)); break;
 case '/':
 if (b != 0) System.out.println("Resultado: " + (a / b));
 else System.out.println("Divisao por zero.");
 break;
 default: System.out.println("Operacao invalida.");
 }
 }
}

