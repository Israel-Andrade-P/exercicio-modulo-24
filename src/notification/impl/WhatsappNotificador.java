package notification.impl;

import notification.Notificador;

public class WhatsappNotificador implements Notificador {
    @Override
    public void enviarMensagem(String message) {
        System.out.println("Mensagem enviada via WHATSAPP:\n" + message);
    }
}
