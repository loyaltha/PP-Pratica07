package biblioteca;

public class Enciclopedia implements Imprimivel, ItemAcervo {
    private String titulo;
    private int volume;

    private static int totalEnciclopedias = 0;

    public Enciclopedia (String titulo, int volume) {
        this.titulo = titulo;
        this.volume = volume;
        Enciclopedia.totalEnciclopedias++;
        System.out.println("Enciclopédia '" + this.titulo + "' cadastrada no sistema.");
    }

    public static int getTotalEnciclopedias() { return totalEnciclopedias; }

    @Override
    public String getTipo() {
        return "Enciclopédia";
    }

    @Override
    public String getTitulo() {
        return titulo + " (Vol. " + volume + ")";
    }

    @Override
    public void imprimirDados() {
        System.out.println("Item de Acervo: " + getTipo() + " | " + getTitulo() + " | Status: Apenas leitura no local");
    }
}