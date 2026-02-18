


public class Pelicula {
    private final String titulo;
    private final String director;
    private final int duracion;
    private final int releasedYear;
    private final boolean isClassic;


    public Pelicula(String titulo, String director, int duracion, int releasedYear, boolean isClassic) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.releasedYear = releasedYear;
        this.isClassic = isClassic;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public int getDuracion() {
        return duracion;
    }

    public int getReleasedYear() {
        return releasedYear;
    }
    public boolean isClassic() {
        return isClassic;
    }
    @Override
    public String toString() {
        return "Pelicula"+ " " +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", duracion=" + duracion +
                ", releasedYear=" + releasedYear +
                ", isClassic=" + isClassic +
                '}';
    }
    
}


    