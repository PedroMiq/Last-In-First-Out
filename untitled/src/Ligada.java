public class Ligada {

    private class Elemento {
        String valor;
        Elemento abaixo;
    }

    private Elemento topo;

    public Ligada() {
        this.topo = null;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public void empilhar(String x) {
        Elemento novo = new Elemento();
        novo.valor = x;
        novo.abaixo = topo;
        topo = novo;
        System.out.println("Empilhado (Ligada): " + x);
    }

    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha Vazia!");
            return null;
        }
        String valorSaindo = topo.valor;
        topo = topo.abaixo;
        return valorSaindo;
    }
}
