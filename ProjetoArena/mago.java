public class Mago extends Personagem {
    private int poderMagico;

       public Mago(String nome, int nivel, int poderMagico) {
        super(nome, nivel, 40 + nivel* 10.3);
        this.poderMagico = poderMagico;
       }

       @Override
       public int calcularDano() {
        return getNivek()* 2 + poderMagico *4;
       }
       }

