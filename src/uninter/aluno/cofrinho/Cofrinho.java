package uninter.aluno.cofrinho;

import java.util.ArrayList;

public class Cofrinho {

    ArrayList<Moeda> lista = new ArrayList<>(); // lista de moedas

    public void adicionar(Moeda moeda){
        if(moeda != null) lista.add(moeda);
    } //verifica se não é nulo e depois adiciona a lista

    public boolean remover(Moeda moeda){
        return lista.remove(moeda);
    } // remove da lista

    public void listagemMoedas(){
        for (Moeda moeda : lista){
            System.out.println(moeda.info());
        }
    } // mostra oque tem na lista

    public double totalConvertido(){
        double soma = 0.0;
        for (Moeda moeda : lista){
           soma += moeda.converter();
        }
        System.out.println("O total convertido para Real? " + soma);
        return soma;
    } //converte tudo para real
















}
