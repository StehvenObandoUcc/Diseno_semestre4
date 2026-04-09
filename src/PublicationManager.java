import java.util.ArrayList;

public class PublicationManager {
    private ArrayList<Publicacion> publicaciones;

    public PublicationManager() {
        publicaciones = new ArrayList<>();
    }

    public void agregar(Publicacion p) {
        publicaciones.add(p);
    }

    public void mostrar() {
        if (publicaciones.isEmpty()) {
            System.out.println("No hay publicaciones para mostrar.");
            return;
        }
        for (int i = 0; i < publicaciones.size(); i++) {
            System.out.println((i + 1) + ". " + publicaciones.get(i));
        }
    }

    public void editar(int index, Publicacion nueva) {
        if (index >= 0 && index < publicaciones.size()) {
            publicaciones.set(index, nueva);
            System.out.println("Publicación actualizada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void eliminar(int index) {
        if (index >= 0 && index < publicaciones.size()) {
            publicaciones.remove(index);
            System.out.println("Publicación eliminada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public ArrayList<Publicacion> getPublicaciones() {
        return publicaciones;
    }
}