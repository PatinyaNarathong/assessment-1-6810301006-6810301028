package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** A read-only list of movies with simple queries. */
public final class MovieCatalog {
  private final List<Movie> movies;

  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /** Returns the movies with the given rating, sorted in natural order. */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted().toList(); // ใช้ compareTo ของ Movie
  }

  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /** Returns the most recently released movies, up to the given limit. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /** Finds a movie by title, ignoring case. */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
