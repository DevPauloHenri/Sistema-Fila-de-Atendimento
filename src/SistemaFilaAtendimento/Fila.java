
package SistemaFilaAtendimento;

public class Fila {
    private Cliente[] clientes = new Cliente[5];
    private int inicio = 0;
    private int fim = 0;
    private int quantidade = 0;
    public void adicionar(Cliente cliente) {
        if (quantidade == clientes.length) {
            System.out.println("\nFila cheia!");
            return;
        }
        clientes[fim] = cliente;
        fim = (fim + 1) % clientes.length;
        quantidade++;
        System.out.println();
        System.out.println("Cliente adicionado: " + cliente.getNome());
        System.out.println("Senha: " + cliente.getSenha());
    }
    public void remover() {
        if (quantidade == 0) {
            System.out.println("Fila vazia!");
            return;
        }
        Cliente atendido = clientes[inicio];
        clientes[inicio] = null;
        inicio = (inicio + 1) % clientes.length;
        quantidade--;
        System.out.println("Cliente atendido: " + atendido.getNome());
        System.out.println("Senha: " + atendido.getSenha());
    }
    public void listar() {
        System.out.println();
        if (quantidade == 0) {
            System.out.println("Fila vazia!");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            int posicao = (inicio + i) % clientes.length;
            Cliente cliente = clientes[posicao];
            System.out.println("Nome: " + cliente.getNome());
            System.out.println("Senha: " + cliente.getSenha());
            if (i < quantidade - 1) {
                System.out.println();
            }
        }
    }
    public int contar() {
        return quantidade;
    }
    public Cliente buscarPorSenha(int senha) {
        for (int i = 0; i < quantidade; i++) {
            int posicao = (inicio + i) % clientes.length;
            Cliente atual = clientes[posicao];

            if (atual.getSenha() == senha) {
                return atual;
            }
        }
        return null;
    }
    public void consultarPosicao(int senha) {
        if (quantidade == 0) {
            System.out.println("Fila vazia!");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            int posicao = (inicio + i) % clientes.length;
            Cliente atual = clientes[posicao];
            if (atual.getSenha() == senha) {
                System.out.println("Cliente: " + atual.getNome()
                        + " | Posição: " + (i + 1));
                if (i == 0) {
                    System.out.println("À frente: ninguém");
                } else {
                    int posAnterior = (inicio + i - 1) % clientes.length;
                    Cliente anterior = clientes[posAnterior];
                    System.out.println("À frente: " + anterior.getNome()
                            + " (senha " + anterior.getSenha() + ")");
                }
                if (i == quantidade - 1) {
                    System.out.println("Atrás: ninguém");
                } else {
                    int posProximo = (inicio + i + 1) % clientes.length;
                    Cliente proximo = clientes[posProximo];
                    System.out.println("Atrás: " + proximo.getNome() + " (senha " + proximo.getSenha() + ")");
                }
                return;
            }
        }
        System.out.println("Cliente com senha " + senha + " não encontrado na fila!");
    }
}
