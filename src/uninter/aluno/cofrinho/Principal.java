package uninter.aluno.cofrinho;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner para colocar informações de fora
        Cofrinho cofrinho = new Cofrinho(); // Colocar o objeto para ser utilizado

        String menu1 = """
                COFRINHO:
                1-Adicionar Moeda
                2-Remover Moeda
                3-Listar Moeda
                4-Calcular total convertido para Real
                0-Encerrar
                """;

        String menu2 = """
                Escolha Moeda:
                1-Real:
                2-Dolar:
                3-Euro
                """;

        int opcao = -1; // opção -1 pois tem uma opção valida 0

        while (opcao != 0){ // while para o loop
            System.out.println(menu1);
            opcao = scanner.nextInt();

            switch (opcao){ // para tratar as opções

                case 1: // adiciona os valores na arrayList que esta no cofrinho especificando a classe filha

                    System.out.println(menu2);
                    int moeda = scanner.nextInt();
                    System.out.println("Digite o valor: ");
                    double valor = scanner.nextDouble();

                    if(moeda == 1){
                        cofrinho.adicionar(new Real(valor));
                    } else if(moeda == 2){
                        cofrinho.adicionar(new Dolar(valor));
                    } else if(moeda == 3){
                        cofrinho.adicionar(new Euro(valor));
                    } else{
                        System.out.println("Digite uma opção valida");
                    }
                    break;
                case 2:

                    if(cofrinho.lista.isEmpty()){
                        System.out.println("Não tem nenhum valor para ser removido");
                        break;
                    } // vendo se tem algo dentro da arrayList para ser aceito remover

                    System.out.println(menu2);
                    int moedaRemover = scanner.nextInt();
                    System.out.println("Digite o valor: ");
                    double valorRemover = scanner.nextDouble();

                    for (int i = 0; i < cofrinho.lista.size(); i++){ //ler a arrayList para manipular a remoção dela
                        Moeda tipo = cofrinho.lista.get(i);

                        // if para ver se a opção é valida, se o tipo escolhido é de qual classe
                        // e se o valor colocado é o valor que esta salvo, para finalmente remover

                        if(moedaRemover == 1 && tipo instanceof Real && tipo.getValor() == valorRemover ){
                            cofrinho.lista.remove(i);
                            cofrinho.remover(tipo);
                            break;
                        }

                        if(moedaRemover == 2 && tipo instanceof Dolar && tipo.getValor() == valorRemover){
                            cofrinho.lista.remove(i);
                            cofrinho.remover(tipo);
                            break;
                        }

                        if(moedaRemover == 3 && tipo instanceof Euro && tipo.getValor() == valorRemover ){
                            cofrinho.lista.remove(i);
                            cofrinho.remover(tipo);
                            break;
                        }
                    }

                    break;
                case 3: // mostra os itens salvos na arrayList
                    cofrinho.listagemMoedas();
                    break;
                case 4: // total convertido em Real
                    double total = cofrinho.totalConvertido();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Digite uma opção valida");

            }
        }


    }

}
