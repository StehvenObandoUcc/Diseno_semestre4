import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido al sistema de publicaciones.");
        System.out.println("Seleccione el tipo de publicación:");
        System.out.println("1. Libro");
        System.out.println("2. Disco");
        System.out.println("3. Video");

        int tipo = leerEntero(sc, "Ingrese el número correspondiente:");

        sc.nextLine(); // Consumir el salto de línea

        System.out.println("Ingrese el título de la publicación:");
        String titulo = sc.nextLine();

        double precio = leerDecimal(sc, "Ingrese el precio:");

        switch (tipo) {
            case 1:
                procesarLibro(sc, titulo, precio);
                break;
            case 2:
                procesarDisco(sc, titulo, precio);
                break;
            case 3:
                procesarVideo(sc, titulo, precio);
                break;
            default:
                System.out.println("Opción inválida.");
        }

        sc.close();
    }

    private static void procesarLibro(Scanner sc, String titulo, double precio) {
        int paginas = leerEntero(sc, "Ingrese el número de páginas:");
        int anio = leerEntero(sc, "Ingrese el año de publicación:");
        Libro libro = new Libro(titulo, precio, paginas, anio);
        System.out.println("Detalles del libro:");
        System.out.println(libro);
    }

    private static void procesarDisco(Scanner sc, String titulo, double precio) {
        int minutos = leerEntero(sc, "Ingrese la duración en minutos:");
        Disco disco = new Disco(titulo, precio, minutos);
        System.out.println("Detalles del disco:");
        System.out.println(disco);
    }

    private static void procesarVideo(Scanner sc, String titulo, double precio) {
        float horas = (float) leerDecimal(sc, "Ingrese la duración en horas:");
        System.out.println("Seleccione el idioma:");
        System.out.println("1. español");
        System.out.println("2. inglés");
        System.out.println("3. portugués");
        System.out.println("4. francés");
        System.out.println("5. alemán");
        System.out.println("6. italiano");
        int idIdioma = leerEntero(sc, "Ingrese el número correspondiente:");
        Idioma idioma;
        switch (idIdioma) {
            case 1:
                idioma = Idioma.ESPANOL;
                break;
            case 2:
                idioma = Idioma.INGLES;
                break;
            case 3:
                idioma = Idioma.PORTUGUES;
                break;
            case 4:
                idioma = Idioma.FRANCES;
                break;
            case 5:
                idioma = Idioma.ALEMAN;
                break;
            case 6:
                idioma = Idioma.ITALIANO;
                break;
            default:
                System.out.println("Idioma inválido, usando español por defecto.");
                idioma = Idioma.ESPANOL;
        }
        Video video = new Video(titulo, precio, idioma, horas);
        System.out.println("Detalles del video:");
        System.out.println(video);
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Entrada inválida. Intente de nuevo:");
            sc.next();
        }
        int valor = sc.nextInt();
        if (valor < 0) {
            System.out.println("El valor no puede ser negativo. Usando 0.");
            return 0;
        }
        return valor;
    }

    private static double leerDecimal(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.println("Entrada inválida. Intente de nuevo:");
            sc.next();
        }
        double valor = sc.nextDouble();
        if (valor < 0) {
            System.out.println("El valor no puede ser negativo. Usando 0.");
            return 0;
        }
        return valor;
    }
}