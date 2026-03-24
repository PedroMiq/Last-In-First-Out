public class Estatica {
    private String[] elementos;
    private int topo;

    public Estatica(int tamanho) {
        this.elementos = new String[tamanho];
        this.topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == elementos.length - 1;
    }

    public void empilhar(String x) {
        if (estaCheia()) {
            System.out.println("Erro: Pilha Cheia! Nao foi possivel inserir " + x);
            return;
        }
        elementos[++topo] = x;
        System.out.println("Empilhado (Estatica): " + x);
    }

    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha Vazia!");
            return null;
        }
        return elementos[topo--];
    }
}
