import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        MovieCollection collection = new MovieCollection();

        try {
            collection.loadFromJson("movies.json");

            collection.displayAllMovies();

            collection.restoreOriginalOrder();

            collection.sortByYearAscending();
            collection.displayAllMovies();

            collection.restoreOriginalOrder();

            collection.sortByYearDescending();
            collection.displayAllMovies();

            collection.restoreOriginalOrder();



            Map<Movie, String> moviesAndRoles = collection.findMoviesAndRolesByActor("Orlando Bloom");
            if (moviesAndRoles.isEmpty()) {
                System.out.println("No movies found.");
            } else {
                System.out.println("Found " + moviesAndRoles.size() + " movie(s):\n");
                for (Map.Entry<Movie, String> entry : moviesAndRoles.entrySet()) {
                    System.out.println(entry.getKey().getName() +
                            " - Role: " + entry.getValue());
                }
            }

            List<String> allActors = collection.getAllActorsWithRoles();
            System.out.println("Total unique actors: " + allActors.size() + "\n");
            for (String actorInfo : allActors) {
                System.out.println(actorInfo);
            }

            List<Movie> selection = collection.findMoviesByActor("Martin Freeman");
            List<Movie> sortedSelection = collection.sortSelection(selection, "year", true);
            System.out.println("Martin Freeman's movies sorted by year (ascending):\n");
            for (Movie movie : sortedSelection) {
                System.out.println(movie.getName() + " (" + movie.getYear() + ")");
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}