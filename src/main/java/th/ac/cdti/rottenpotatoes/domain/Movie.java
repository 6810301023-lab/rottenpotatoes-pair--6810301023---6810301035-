package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/** A movie in the Rotten Potatoes catalog. */
public record Movie(String title, Rating rating, String description, LocalDate releaseDate)
        implements Comparable<Movie> {

    /** Validates fields and applies release rules. */
    public Movie {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(releaseDate, "releaseDate");
        if (title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (releaseDate.getYear() < 1930) {
            throw new IllegalArgumentException("release year must be 1930 or later");
        }
        if (!ReleasePolicy.isAllowed(releaseDate, rating)) {
            throw new IllegalArgumentException(
                    "rating is required for movies released on or after 1 November 1968");
        }
        title = title.strip();
        description = description == null ? "" : description;
    }

    @Override
    public int compareTo(Movie other) {
        return title.compareToIgnoreCase(other.title);
    }
}