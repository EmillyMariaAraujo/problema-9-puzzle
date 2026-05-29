import java.util.*;

public class Puzzle {

    static final String OBJETIVO = "X12345678";

    static class No {
        String estado;
        No pai;
        String acao;
        int profundidade;

        No(String estado, No pai, String acao, int profundidade) {
            this.estado = estado;
            this.pai = pai;
            this.acao = acao;
            this.profundidade = profundidade;
        }
    }

    public static void main(String[] args) {
        String[] nomes = {
                "Puzzle 1 - informado na atividade",
                "Puzzle 2 - informado na atividade",
                "Puzzle 3 - escolhido",
                "Puzzle 4 - escolhido"
        };

        String[] testes = {
                "46281375X",
                "64281375X",
                "125X34678",
                "12563478X"
        };

        for (int i = 0; i < testes.length; i++) {
            System.out.println("====================================");
            System.out.println(nomes[i]);
            System.out.println("Estado inicial:");
            imprimirEstado(testes[i]);

            No solucao = buscaEmLargura(testes[i]);

            if (solucao == null) {
                System.out.println("Resultado: sem solução para o objetivo definido.");
            } else {
                imprimirSolucao(solucao);
            }
        }
    }

    static No buscaEmLargura(String estadoInicial) {
        Queue<No> fila = new LinkedList<>();
        Set<String> visitados = new HashSet<>();

        No inicial = new No(estadoInicial, null, "Estado inicial", 0);
        fila.add(inicial);
        visitados.add(estadoInicial);

        while (!fila.isEmpty()) {
            No atual = fila.poll();

            if (ehObjetivo(atual.estado)) {
                return atual;
            }

            for (No filho : gerarFilhos(atual)) {
                if (!visitados.contains(filho.estado)) {
                    visitados.add(filho.estado);
                    fila.add(filho);
                }
            }
        }

        return null;
    }

    static boolean ehObjetivo(String estado) {
        return estado.equals(OBJETIVO);
    }

    static List<No> gerarFilhos(No atual) {
        List<No> filhos = new ArrayList<>();

        int posicaoX = atual.estado.indexOf('X');
        int linha = posicaoX / 3;
        int coluna = posicaoX % 3;

        int[] dLinha = {-1, 1, 0, 0};
        int[] dColuna = {0, 0, -1, 1};
        String[] acoes = {"CIMA", "BAIXO", "ESQUERDA", "DIREITA"};

        for (int i = 0; i < 4; i++) {
            int novaLinha = linha + dLinha[i];
            int novaColuna = coluna + dColuna[i];

            if (novaLinha >= 0 && novaLinha < 3 && novaColuna >= 0 && novaColuna < 3) {
                int novaPosicao = novaLinha * 3 + novaColuna;

                String novoEstado = trocar(atual.estado, posicaoX, novaPosicao);
                No filho = new No(novoEstado, atual, acoes[i], atual.profundidade + 1);

                filhos.add(filho);
            }
        }

        return filhos;
    }

    static String trocar(String estado, int i, int j) {
        char[] caracteres = estado.toCharArray();

        char temp = caracteres[i];
        caracteres[i] = caracteres[j];
        caracteres[j] = temp;

        return new String(caracteres);
    }

    static void imprimirSolucao(No solucao) {
        List<No> caminho = new ArrayList<>();

        No atual = solucao;
        while (atual != null) {
            caminho.add(atual);
            atual = atual.pai;
        }

        Collections.reverse(caminho);

        System.out.println("Solução encontrada!");
        System.out.println("Quantidade total de passos: " + solucao.profundidade);
        System.out.println();

        for (int i = 0; i < caminho.size(); i++) {
            No no = caminho.get(i);

            System.out.println("Passo " + i);
            System.out.println("Ação realizada: " + no.acao);
            imprimirEstado(no.estado);
            System.out.println();
        }
    }

    static void imprimirEstado(String estado) {
        for (int i = 0; i < 9; i++) {
            System.out.print(estado.charAt(i) + " ");

            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
    }
}