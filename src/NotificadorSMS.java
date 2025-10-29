public class NotificadorSMS extends NotificadorDecorador{
    public NotificadorSMS(INotificador notificador) {
        super(notificador);
    }
    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando SMS: " + mensaje);
    }
}
