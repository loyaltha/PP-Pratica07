package biblioteca;

public interface BibliotecaMediator {
    boolean solicitarEmprestimo(Usuario usuario, ItemEmprestavel item);
    boolean solicitarRenovacao(Usuario usuario, ItemEmprestavel item);
    void solicitarDevolucao(Usuario usuario);
}