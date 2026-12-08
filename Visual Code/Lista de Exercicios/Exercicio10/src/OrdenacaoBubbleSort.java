import java.util.Arrays;

public class OrdenacaoBubbleSort {

    public static void bubbleSort(int[] vetor) {
        if (vetor == null || vetor.length <= 1) {
            return;
        }

        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;

            // A cada passagem, o maior elemento restante "borbulha" para o final
            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                }
            }

            // Se nenhuma troca ocorreu na passagem, o vetor já está ordenado
            if (!trocou) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] numeros = {42, 7, 19, 3, 25};

        System.out.println("Antes da ordenação:  " + Arrays.toString(numeros));
        bubbleSort(numeros);
        System.out.println("Depois da ordenação: " + Arrays.toString(numeros));
    }
}
