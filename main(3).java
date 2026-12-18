import java.util.ArrayList;
import java.util.List;

// Interface de autenticacao
interface Autenticavel {
    boolean autenticar(String token);
}

// Classe abstrata de notificacao (superclasse)
abstract class Notificacao {
    protected String destinatario;

    public Notificacao(String destinatario) {
        this.destinatario = destinatario;
    }

    public abstract void enviar(String mensagem);
}

// Classe Email
class Email extends Notificacao {
    private String assunto;

    public Email(String destinatario, String assunto) {
        super(destinatario);
        this.assunto = assunto;
    }

    @Override
    public void enviar(String mensagem) { //formato de descricao do email
        System.out.println("=== ENVIO DE E-MAIL ===");
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Assunto: " + assunto);
        System.out.println("Mensagem: " + mensagem);
        System.out.println();
    }
}

// Classe SMS
class SMS extends Notificacao implements Autenticavel {
    private boolean autenticado = false;
    private final String tokenCorreto = "1234";

    public SMS(String destinatario) {
        super(destinatario);
    }

    @Override
    public boolean autenticar(String token) {
        autenticado = tokenCorreto.equals(token);
        return autenticado;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("=== ENVIO DE SMS ===");

        if (autenticado) {
            System.out.println("Destinatario: " + destinatario);
            System.out.println("Mensagem: " + mensagem);
        } else {
            System.out.println("Falha: permissao negada!");
            System.out.println("O SMS nao foi enviado.");
        }

        System.out.println();
    }
}

// Gerenciador de notificacoes
class GerenciadorNotificacoes {

    public static void dispararEmMassa(
            List<Notificacao> notificacoes, String mensagem) {

        // Polimorfismo: cada objeto executa seu proprio metodo enviar()
        //a mensagem original vai ser enviada mas o metodo do email e do sms vao ser diferentes
        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar(mensagem);
        }
    }
}

// Classe principal
//aqui vai ficar as informações e aparecer na descrição
public class Main {

    public static void main(String[] args) {

        //canais de notificacao
        Email email1 = new Email("ana@email.com", "Aviso importante");

        SMS sms1 = new SMS("11999990000");
        SMS sms2 = new SMS("11888880000");

        //Autenticando apenas um SMS
        sms1.autenticar("1234");
        sms2.autenticar("0000");

        //lista com diferentes notificacoes (polimorfismo)
        List<Notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(email1);
        notificacoes.add(sms1);
        notificacoes.add(sms2);

        //Mensagem que sera enviada
        String mensagem = "Sua conta foi atualizada!";

        //Envio em massa: qualquer objeto do tipo Notificacao (E-mail ou SMS)
        GerenciadorNotificacoes.dispararEmMassa(
                notificacoes, mensagem);
    }
}
