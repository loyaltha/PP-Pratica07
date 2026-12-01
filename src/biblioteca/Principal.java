package biblioteca;

public class Principal {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE BIBLIOTECA INICIADO ---\n");

        // Instanciando o Mediador central da biblioteca (Padrão Mediator)
        BibliotecaMediator mediadorBiblioteca = new SistemaBibliotecaMediator();

        // Criando itens do acervo
        Livro livro1 = new Livro("Padrões de Projeto", "Erich Gamma");
        Revista revista1 = new Revista("Ciência Hoje", 42);
        Enciclopedia enciclopedia1 = new Enciclopedia("Barsa", 1);

        //soma todos os itens do acervo
        int totalGeralAcervo = Livro.getTotalLivros() + Revista.getTotalRevistas() + Enciclopedia.getTotalEnciclopedias();

        System.out.println("\n--- RESUMO DO ACERVO ---");
        System.out.println("Total de livros cadastrados: " + Livro.getTotalLivros());
        System.out.println("Total de revistas cadastradas: " + Revista.getTotalRevistas());
        System.out.println("Total de enciclopédias cadastradas: " + Enciclopedia.getTotalEnciclopedias());
        System.out.println("Total geral de itens no acervo: " + totalGeralAcervo + "\n");

        // Criando as notificações base decoradas dinamicamente (Padrão Decorator + DIP)
        // Aluno: Notificação via Console decorada com SMS
        ServicoNotificacao notifAluno = new NotificacaoSMSDecorator(
                                            new NotificacaoConsole()
                                        );
        
        System.out.println();

        // Professor: Notificação via E-mail decorada com WhatsApp, SMS e Log de Auditoria
        ServicoNotificacao notifProf = new NotificacaoLogDecorator(
                                           new NotificacaoWhatsAppDecorator(
                                               new NotificacaoSMSDecorator(
                                                   new NotificacaoEmail()
                                               )
                                           )
                                       );

        // Injetando a abstração ServicoNotificacao e o BibliotecaMediator nos usuários
        Aluno aluno1 = new Aluno("João Silva", 12345, notifAluno, mediadorBiblioteca);
        Professor prof1 = new Professor("Marco Maciel", "Computação", notifProf, mediadorBiblioteca);

        // Polimorfismo e Inversão de Dependência (Alugando diferentes ItemEmprestavel via Mediator)
        System.out.println("--- ALUGUÉIS ---");
        aluno1.alugar(livro1); // Notifica via Console + SMS
        System.out.println();

        prof1.alugar(revista1); // Aluga Revista e notifica via E-mail + SMS + WhatsApp + Log
        System.out.println();

        // Sobrecarga (Renovação)
        System.out.println("--- RENOVAÇÃO ---");
        aluno1.alugar(livro1, true);
        System.out.println();

        // Devolução
        System.out.println("--- DEVOLUÇÃO ---");
        prof1.devolver();
        System.out.println();

        // Testando a Interface (imprimirDados) e o Polimorfismo
        System.out.println("--- DADOS DOS OBJETOS (Interface Imprimivel) ---");
        livro1.imprimirDados();
        revista1.imprimirDados();
        enciclopedia1.imprimirDados();
        System.out.println();

        aluno1.imprimirDados();
        System.out.println();

        prof1.imprimirDados();
    }
}