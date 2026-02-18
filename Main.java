     public class Main {
    public static void main(String[] args) {

        Catalogo catalogo = new Catalogo(5);

        Pelicula p1 = new Pelicula("Oblivion", "Joseph Kosinski", 123, 2013, false);
        Pelicula p2 = new Pelicula("Five Nights At freddys", "Emma Tami", 95, 2023, false);
        Pelicula p3 = new Pelicula("DuNston checks in", "Ken Kwapis", 84, 1996, true);

        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);

        catalogo.mostrarCatalogo();
    }
}
   
