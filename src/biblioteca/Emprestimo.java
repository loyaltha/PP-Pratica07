package biblioteca;

public class Emprestimo implements Imprimivel {
    private Usuario usuario;
    private ItemEmprestavel item;
    private boolean ativo;

    public Emprestimo(Usuario usuario, ItemEmprestavel item) {
        this.usuario = usuario;
        this.item = item;
        this.ativo = true;
    }

    @Override
    public void imprimirDados() {
        System.out.println("EMPRÉSTIMO | Usuário: " + usuario.getNome() + 
                           " | Item (" + item.getTipo() + "): " + item.getTitulo() + 
                           " | Status Ativo: " + (ativo ? "Sim" : "Não"));
    }

    public Usuario getUsuario() { return usuario; }
    public ItemEmprestavel getItem() { return item; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}