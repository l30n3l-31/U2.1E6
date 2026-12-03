public class RedSocial {
    public void enviarSolicitud(Usuario remitente, Usuario receptor) {
        if (remitente == null || receptor == null) {
            return;
        }
        String mensaje = "@" + remitente.getNombreUsuario() + " te ha enviado una solicitud de amistad.";
        receptor.recibirNotificacion(mensaje);
        System.out.println("[RedSocial] Solicitud enviada de @" + remitente.getNombreUsuario()
                + " hacia @" + receptor.getNombreUsuario());
    }
}