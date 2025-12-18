import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class MovieCollection {
    private List<Movie> movies;
    private List<Movie> originalOrder;

    public MovieCollection() {
        this.movies = new ArrayList<>();
        this.originalOrder = new ArrayList<>();
    }

    public void loadFromJson(String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        Map<String, Object> jsonData = mapper.readValue(
                new File(filePath),
                new TypeReference<Map<String, Object>>() {}
        );

        List<Map<String, Object>> moviesData = (List<Map<String, Object>>) jsonData.get("movies");

        for (Map<String, Object> movieData : moviesData) {
            Movie movie = new Movie();

            movie.setName((String) movieData.get("name"));
            movie.setYear((Integer) movieData.get("year"));
            movie.setDescription((String) movieData.get("description"));

            Map<String, String> directorData = (Map<String, String>) movieData.get("director");
            Director director = new Director(directorData.get("fullName"));
            movie.setDirector(director);

            List<Map<String, String>> castData = (List<Map<String, String>>) movieData.get("cast");
            List<Actor> actors = new ArrayList<>();
            for (Map<String, String> actorData : castData) {
                Actor actor = new Actor(actorData.get("fullName"), actorData.get("role"));
                actors.add(actor);
            }
            movie.setCast(actors);

            movies.add(movie);
        }
    }

    public List<Movie> getMovies() {
        return new ArrayList<>(movies);
    }

    public void displayAllMovies() {
        if (movies.isEmpty()) {
            System.out.println("No movies in collection.");
            return;
        }
        System.out.println("Total: " + movies.size() + " entries\n");

        for (Movie movie : movies) {
            System.out.println(movie);
            System.out.println();
        }
    }

    public void restoreOriginalOrder() {
        movies = new ArrayList<>(originalOrder);
    }

    public int getSize() {
        return movies.size();
    }

    public List<Movie> searchByName(String searchQuery) {
        List<Movie> result = new ArrayList<>();
        String query = searchQuery.toLowerCase();

        for (Movie movie : movies) {
            if (movie.getName().toLowerCase().contains(query)) {
                result.add(movie);
            }
        }

        return result;
    }

    public void sortByYearAscending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparingInt(Movie::getYear));
        movies = sorted;
    }

    public void sortByYearDescending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparingInt(Movie::getYear).reversed());
        movies = sorted;
    }

    public void sortByNameAscending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER));
        movies = sorted;
    }

    public void sortByNameDescending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER).reversed());
        movies = sorted;
    }

    public void sortByDirectorAscending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return m1.getDirector().getFullName()
                        .compareToIgnoreCase(m2.getDirector().getFullName());
            }
        });
        movies = sorted;
    }

    public void sortByDirectorDescending() {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie m1, Movie m2) {
                return m2.getDirector().getFullName()
                        .compareToIgnoreCase(m1.getDirector().getFullName());
            }
        });
        movies = sorted;
    }

    public List<Movie> findMoviesByActor(String actorName) {
        List<Movie> result = new ArrayList<>();
        String searchName = actorName.toLowerCase();

        for (Movie movie : movies) {
            for (Actor actor : movie.getCast()) {
                if (actor.getFullName().toLowerCase().contains(searchName)) {
                    result.add(movie);
                    break;
                }
            }
        }
        return result;
    }

    public List<Movie> findMoviesByDirector(String directorName) {
        List<Movie> result = new ArrayList<>();
        String searchName = directorName.toLowerCase();

        for (Movie movie : movies) {
            if (movie.getDirector().getFullName().toLowerCase().contains(searchName)) {
                result.add(movie);
            }
        }
        return result;
    }

    public List<Movie> findMoviesByYear(int year) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getYear() == year) {
                result.add(movie);
            }
        }
        return result;
    }

    public Map<Movie, String> findMoviesAndRolesByActor(String actorName) {
        Map<Movie, String> result = new LinkedHashMap<>();
        String searchName = actorName.toLowerCase();

        for (Movie movie : movies) {
            for (Actor actor : movie.getCast()) {
                if (actor.getFullName().toLowerCase().contains(searchName)) {
                    result.put(movie, actor.getRole());
                    break;
                }
            }
        }
        return result;
    }

    public List<String> getAllActorsWithRoles() {
        Set<String> uniqueActors = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        for (Movie movie : movies) {
            for (Actor actor : movie.getCast()) {
                uniqueActors.add(actor.getFullName() + " - " + actor.getRole());
            }
        }

        return new ArrayList<>(uniqueActors);
    }

    public List<Movie> sortSelection(List<Movie> selection, String field, boolean ascending) {
        List<Movie> sorted = new ArrayList<>(selection);
        Comparator<Movie> comparator = null;

        switch (field.toLowerCase()) {
            case "year":
                comparator = Comparator.comparingInt(Movie::getYear);
                break;
            case "name":
                comparator = Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER);
                break;
            case "director":
                comparator = Comparator.comparing(
                        movie -> movie.getDirector().getFullName(),
                        String.CASE_INSENSITIVE_ORDER
                );
                break;
            default:
                comparator = Comparator.comparing(Movie::getName);
        }

        if (!ascending) {
            comparator = comparator.reversed();
        }
        sorted.sort(comparator);
        return sorted;
    }
}