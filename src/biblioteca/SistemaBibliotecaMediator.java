package biblioteca;

public class SistemaBibliotecaMediator implements BibliotecaMediator {

    @Override
    public boolean solicitarEmprestimo(Usuario usuario, ItemEmprestavel item) {
        ServicoNotificacao notificador = usuario.getNotificador();

        if (usuario.getEmprestimoAtivo() != null) {
            notificador.notificar(usuario.getNome() + " já possui o item '" + usuario.getEmprestimoAtivo().getItem().getTitulo() + "' em mãos.");
            return false;
        }
        if (!item.getDisponivel()) {
            notificador.notificar("O item '" + item.getTitulo() + "' não está disponível no momento.");
            return false;
        }

        // O mediador coordena a mudança de estado entre as classes
        item.setDisponivel(false);
        Emprestimo novoEmprestimo = new Emprestimo(usuario, item);
        usuario.setEmprestimoAtivo(novoEmprestimo);

        notificador.notificar(usuario.getNome() + " alugou o item (" + item.getTipo() + "): " + item.getTitulo());
        notificador.notificar("Prazo para devolução: " + usuario.obterDiasDevolucao() + " dias.");
        return true;
    }

    @Override
    public boolean solicitarRenovacao(Usuario usuario, ItemEmprestavel item) {
        ServicoNotificacao notificador = usuario.getNotificador();
        Emprestimo emprestimo = usuario.getEmprestimoAtivo();

        if (emprestimo == null || !emprestimo.getItem().equals(item)) {
            notificador.notificar(usuario.getNome() + " não pode renovar um item que não está em sua posse.");
            return false;
        }
        if (!emprestimo.isAtivo()) {
            return false;
        }

        notificador.notificar(usuario.getNome() + " RENOVOU o item: " + item.getTitulo());
        notificador.notificar("Novo prazo para devolução: " + usuario.obterDiasDevolucao() + " dias a partir de hoje.");
        return true;
    }

    @Override
    public void solicitarDevolucao(Usuario usuario) {
        ServicoNotificacao notificador = usuario.getNotificador();
        Emprestimo emprestimo = usuario.getEmprestimoAtivo();

        if (emprestimo == null) {
            notificador.notificar(usuario.getNome() + " não tem nenhum item para devolver.");
            return;
        }
        if (!emprestimo.isAtivo()) {
            notificador.notificar("Este empréstimo já foi encerrado.");
            return;
        }

        // O mediador libera o item e limpa o vínculo do usuário
        emprestimo.getItem().setDisponivel(true);
        usuario.setEmprestimoAtivo(null);
        emprestimo.setAtivo(false);

        notificador.notificar(usuario.getNome() + " devolveu o item: " + emprestimo.getItem().getTitulo());
    }
}