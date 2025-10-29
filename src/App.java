import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccione el tipo de notificación:");
        System.out.println("1. Solo Email");
        System.out.println("2. Email + SMS");
        System.out.println("3. Email + SMS + WhatsApp");
        System.out.println("4. Email + SMS + WhatsApp + Slack");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        System.out.print("Ingrese el mensaje a enviar: ");
        String mensaje = scanner.nextLine();

        INotificador notificador;

        switch (opcion) {
            case 1:
                notificador = new NotificadorEmail();
                break;
            case 2:
                notificador = new NotificadorSMS(new NotificadorEmail());
                break;
            case 3:
                notificador = new NotificadorWhatsApp(
                                  new NotificadorSMS(
                                      new NotificadorEmail()));
                break;
            case 4:
                notificador = new NotificadorSlack(
                                  new NotificadorWhatsApp(
                                      new NotificadorSMS(
                                          new NotificadorEmail())));
                break;
            default:
                System.out.println("Opción no válida. Se usará solo Email.");
                notificador = new NotificadorEmail();
        }

        System.out.println("\n-----Enviando notificación -----");
        notificador.enviar(mensaje);

        scanner.close();
    }
}

