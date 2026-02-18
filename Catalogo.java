public class Catalogo {
    private final Pelicula[] peliculas;
    private int cantidadPeliculas;

    public Catalogo(int capacidad) {
        this.peliculas = new Pelicula[capacidad];
        this.cantidadPeliculas = 0;
    }

    public void agregarPelicula(Pelicula pelicula) {
        if (cantidadPeliculas < peliculas.length) {
            peliculas[cantidadPeliculas] = pelicula;
            cantidadPeliculas++;
        } else {
            System.out.println("No se pueden agregar más películas al catálogo.");
        }
    }

    public void mostrarCatalogo() {
        for (int i = 0; i < cantidadPeliculas; i++) {
            System.out.println(peliculas[i]);
        }
    }
}