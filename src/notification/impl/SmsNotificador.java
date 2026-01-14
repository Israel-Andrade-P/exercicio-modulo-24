package notification.impl;

import notification.Notificador;

public class SmsNotificador implements Notificador {
    @Override
    public void enviarMensagem(String message) {
        System.out.println("Mensagem enviada via SMS:\n" + message);
    }
}
