package service;

import notification.Notificador;

public class UsuarioService {
    private Notificador notificador;

    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrar(String nome) {
        System.out.printf("Usuário %s registrado.\n", nome);
        notificador.enviarMensagem(String.format("Bem vindo %s!\n", nome));
    }
}
