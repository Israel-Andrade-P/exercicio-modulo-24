package notification.impl;

import notification.Notificador;

public class EmailNotificador implements Notificador {
    @Override
    public void enviarMensagem(String message) {
        System.out.println("Mensagem enviada via EMAIL:\n" + message);
    }
}
