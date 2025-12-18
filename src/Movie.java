import java.util.List;
import java.util.Objects;

public class Movie implements Comparable<Movie> {
    private String name;
    private int year;
    private String description;
    private Director director;
    private List<Actor> cast;

    public Movie() {}

    public Movie(String name, int year, String description, Director director, List<Actor> cast) {
        this.name = name;
        this.year = year;
        this.description = description;
        this.director = director;
        this.cast = cast;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public List<Actor> getCast() {
        return cast;
    }

    public void setCast(List<Actor> cast) {
        this.cast = cast;
    }

    @Override
    public int compareTo(Movie other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return year == movie.year &&
                Objects.equals(name, movie.name) &&
                Objects.equals(description, movie.description) &&
                Objects.equals(director, movie.director) &&
                Objects.equals(cast, movie.cast);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year, description, director, cast);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[%d] %s (%s)", year, name, description));
        sb.append("\n   Director: ").append(director);
        sb.append("\n   Cast: ");

        if (cast != null && !cast.isEmpty()) {
            for (int i = 0; i < cast.size(); i++) {
                sb.append(cast.get(i).getFullName());
                if (i < cast.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }
}