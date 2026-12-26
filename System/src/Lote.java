public class Lote {

    private int id;
    private String tipo;
    private int quantidade;

    Lote(int id, String tipo, int quantidade) {
        this.id = id;
        this.tipo = tipo;
        setQuantidade(quantidade);
    }

    int getId() {
        return id;
    }

    String getTipo() {
        return tipo;
    }

    int getQuantidade() {
        return quantidade;
    }

    boolean setQuantidade(int novaQuantidade) {
        if (novaQuantidade < 0) {
            return false;
        }
        quantidade = novaQuantidade;
        return true;
    }

    void mostrar() {
        System.out.println("Lote: " + id + " | " + tipo
                + " | Quantidade: " + quantidade + " Kg");
    }

    String classificarEstoque() {
        if (quantidade >= 200) {
            return "Alto";
        } else if (quantidade >= 100) {
            return "Médio";
        } else {
            return "Baixo";
        }
    }
}