public class NotificadorWhatsApp extends NotificadorDecorador{
    public NotificadorWhatsApp(INotificador notificador) {
        super(notificador);
    }
    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Enviando WhatsApp: " + mensaje);
    }
}
