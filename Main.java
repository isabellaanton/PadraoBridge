

// ---------- IMPLEMENTOR (lado "como enviar") ----------
interface CanalEnvio {
    void enviar(String destinatario, String mensagem);
}

// ---------- CONCRETE IMPLEMENTORS ----------
class EmailCanal implements CanalEnvio {
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[E-MAIL] Para: " + destinatario + " | " + mensagem);
    }
}

class SmsCanal implements CanalEnvio {
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[SMS] Para: " + destinatario + " | " + mensagem);
    }
}

class WhatsAppCanal implements CanalEnvio {
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[WHATSAPP] Para: " + destinatario + " | " + mensagem);
    }
}

// ---------- ABSTRACTION (lado "o que enviar") ----------
// A "ponte" é o atributo 'canal': a abstração delega o envio à implementação.
abstract class Notificacao {
    protected CanalEnvio canal;

    protected Notificacao(CanalEnvio canal) {
        this.canal = canal;
    }

    public abstract void notificar(String destinatario);
}

// ---------- REFINED ABSTRACTIONS ----------
class AlertaSeguranca extends Notificacao {
    public AlertaSeguranca(CanalEnvio canal) {
        super(canal);
    }

    public void notificar(String destinatario) {
        canal.enviar(destinatario, "ALERTA: novo acesso detectado na sua conta!");
    }
}

class PromocaoVendas extends Notificacao {
    private final int desconto;

    public PromocaoVendas(CanalEnvio canal, int desconto) {
        super(canal);
        this.desconto = desconto;
    }

    public void notificar(String destinatario) {
        canal.enviar(destinatario, "Oferta especial: " + desconto + "% de desconto hoje!");
    }
}

class LembreteConsulta extends Notificacao {
    private final String horario;

    public LembreteConsulta(CanalEnvio canal, String horario) {
        super(canal);
        this.horario = horario;
    }

    public void notificar(String destinatario) {
        canal.enviar(destinatario, "Lembrete: sua consulta é amanhã às " + horario + ".");
    }
}

// ---------- CLIENTE ----------
public class Main {
    public static void main(String[] args) {
        // Qualquer tipo de notificação com qualquer canal:
        Notificacao n1 = new AlertaSeguranca(new EmailCanal());
        Notificacao n2 = new AlertaSeguranca(new SmsCanal());
        Notificacao n3 = new PromocaoVendas(new WhatsAppCanal(), 30);
        Notificacao n4 = new LembreteConsulta(new SmsCanal(), "14h");

        n1.notificar("maria@email.com");
        n2.notificar("(85) 99999-0000");
        n3.notificar("(85) 98888-1111");
        n4.notificar("(85) 97777-2222");

        // Trocar o canal em tempo de execução:
        System.out.println("\n--- Trocando o canal em tempo de execução ---");
        n4.canal = new WhatsAppCanal();
        n4.notificar("(85) 97777-2222");
    }
}
