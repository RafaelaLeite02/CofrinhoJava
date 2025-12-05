package uninter.aluno.cofrinho;

public class Dolar extends Moeda{


    public Dolar(double valor) {
        super(valor);
    } // construtor do valor da classe mae

    @Override
    public String info() {
        return "Dolar - " + valor;
    }

    @Override // converter de real para dolar (cotação de hoje)
    public double converter() {
        return this.valor * 5.34;
    }
}
