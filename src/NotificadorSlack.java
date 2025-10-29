public class NotificadorSlack extends NotificadorDecorador{
    public NotificadorSlack(INotificador notificador) {
        super(notificador);
    }

    @Override
    public void enviar(String mensaje) {
        // Primero ejecuta el comportamiento del notificador envuelto
        super.enviar(mensaje);
        // Luego añade su propia funcionalidad
        System.out.println("Enviando mensaje por Slack: " + mensaje);
    }
}