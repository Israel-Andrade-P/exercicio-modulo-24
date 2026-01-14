package factory;

import notification.Notificador;
import notification.impl.EmailNotificador;
import notification.impl.SmsNotificador;
import notification.impl.WhatsappNotificador;

import java.util.Map;
import java.util.function.Supplier;

public class NotificadorFactory {
    private static Map<String, Supplier<Notificador>> notificadores = Map.of(
            "email", EmailNotificador::new,
            "sms", SmsNotificador::new,
            "whatsapp", WhatsappNotificador::new
    );

    public static Notificador createNotificador(String input) {
        if (!notificadores.containsKey(input)) return null;
        return notificadores.get(input).get();
    }
}
