public class Main {
    public static void main(String[] args) {
        RedSocial red = new RedSocial();
        Usuario ana = new Usuario("ana_dev");
        Usuario carlos = new Usuario("carlos_qa");

        red.enviarSolicitud(ana, carlos);
        carlos.mostrarNotificaciones();
    }
}