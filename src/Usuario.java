import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombreUsuario;
    private List<String> listaAmigos;
    private List<String> bandejaNotificaciones;

    public Usuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        this.listaAmigos = new ArrayList<>();
        this.bandejaNotificaciones = new ArrayList<>();
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public List<String> getListaAmigos() {
        return listaAmigos;
    }

    public List<String> getBandejaNotificaciones() {
        return bandejaNotificaciones;
    }

    public void recibirNotificacion(String mensaje) {
        bandejaNotificaciones.add(mensaje);
    }

    public void mostrarNotificaciones() {
        System.out.println("Notificaciones de @" + nombreUsuario + ":");
        for (String notif : bandejaNotificaciones) {
            System.out.println("  * " + notif);
        }
    }
}