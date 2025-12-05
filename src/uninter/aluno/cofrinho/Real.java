package uninter.aluno.cofrinho;

public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    } // construtor do valor da classe mae

    @Override
    public String info() {
        return "Real - " + valor;
    }

    @Override // a base é em real
    public double converter() {
        return this.valor;
    }
}
