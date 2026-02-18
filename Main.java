     public class Main {
    public static void main(String[] args) {

        Catalogo catalogo = new Catalogo(5);

        Pelicula p1 = new Pelicula("Inception", "Nolan", 148, 2010, false);
        Pelicula p2 = new Pelicula("The Godfather", "Coppola", 175, 1972, true);

        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);

        catalogo.mostrarCatalogo();
    }
}
   
