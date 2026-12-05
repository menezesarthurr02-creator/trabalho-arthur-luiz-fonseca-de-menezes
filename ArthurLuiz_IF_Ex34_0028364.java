package projeto1arthurluiz;

public class ArthurLuiz_IF_Ex34_0028364 {

    public static void main(String[] args) {

        System.out.println("ALUNO: Arthur Luiz Fonseca de Menezes - RA: 0028364");

        int[] valores = {12, 45, 7, 89, 23};

        int maior = valores[0];

        for (int valor : valores) {
            if (valor > maior) {
                maior = valor;
            }
        }

        System.out.println("Maior: " + maior);
    }
}