public class Main {
    public static void main(String[] args) {

        System.out.println("--- Pilha Estática ---");
        Estatica p1 = new Estatica(2);
        p1.empilhar("A");
        p1.empilhar("B");
        p1.empilhar("C");
        System.out.println("Saiu: " + p1.desempilhar());

        System.out.println("\n--- Pilha Ligada ---");
        Ligada p2 = new Ligada();
        p2.empilhar("X");
        p2.empilhar("Y");
        System.out.println("Saiu: " + p2.desempilhar());
        System.out.println("Saiu: " + p2.desempilhar());
        p2.desempilhar();
    }
}