package uninter.aluno.cofrinho;

public class Euro extends Moeda{

    public Euro(double valor) {
        super(valor);
    } // construtor do valor da classe mae

    @Override
    public String info() {
        return "Euro - " + valor;
    }

    @Override // converter de real para euro (cotação de hoje)
    public double converter() {
        return this.valor * 6.23;
    }
}
