package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/** A person who uses Rotten Potatoes, with a name and an email address. */
public record Moviegoer(String name, String email) {
  /** Rejects a missing or blank name, and a missing email address or one without {@code @}. */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}