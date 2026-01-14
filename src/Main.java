import factory.NotificadorFactory;
import service.UsuarioService;

void main() {
    UsuarioService usuarioService = new UsuarioService(NotificadorFactory.createNotificador("whatsapp"));
    usuarioService.registrar("Cinthia");
}