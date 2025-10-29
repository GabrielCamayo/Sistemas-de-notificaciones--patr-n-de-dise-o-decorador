public abstract class NotificadorDecorador implements INotificador{
    protected INotificador wrappee;
    public NotificadorDecorador(INotificador notificador) {
        this.wrappee = notificador;
    }
    @Override
    public void enviar(String mensaje) {
        wrappee.enviar(mensaje);
    }
}
