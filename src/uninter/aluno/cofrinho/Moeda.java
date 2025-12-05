package uninter.aluno.cofrinho;

public  abstract class Moeda {
    protected double valor; // atributo valor

    public Moeda(double valor){
        this.valor = valor;
    } // construtor

    // getter e setter do valor para usar em outros lugares
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }

    public abstract String info(); // metodo abstrato info()
    public abstract double converter(); //metodo abstrato converter()




}

