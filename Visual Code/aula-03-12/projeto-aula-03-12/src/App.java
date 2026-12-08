public class App {
    
    static void exibir(String rotulo, double[] notas) {
        System.out.println(rotulo);
        for (int i = 0; i < notas.length; i++) {
            System.out.println("  |  " + notas[i]);
        }
    }
    
    public static void main(String[] args) throws Exception {
        
        double[] notas = { 7.5, 9.0, 4.5, 8.0, 6.0 };
        exibir("Antes", notas);
            System.out.println(notas[i]);
        }
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas.length - 1; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        System.out.println("Notas ordenadas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }
        for (int i = 4; i >= 0; i--){
            for (int j = 0; j < notas.length - 1; j++){
                if (notas[j] < notas[j + 1]){
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        System.out.println("Notas ordenadas de forma decrescente:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }
        System.out.println("Notas ordenadas com bubble sort:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }
    }
}
