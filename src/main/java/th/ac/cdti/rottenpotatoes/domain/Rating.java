package th.ac.cdti.rottenpotatoes.domain;

/** Rating of a movie, with the label printed on the poster. */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  public String label() {
    return label;
  }

  /**
   * Returns the rating whose label is {@code label}, such as {@code PG-13}.
   *
   * @param label the label on the poster
   * @return the matching rating
   * @throws IllegalArgumentException if no rating has this label
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
