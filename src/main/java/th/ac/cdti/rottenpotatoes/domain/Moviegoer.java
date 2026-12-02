package th.ac.cdti.rottenpotatoes.domain;

/** Represents a moviegoer with a name and an email address. */
public record Moviegoer(String name, String email) {
  /** Validates that the name is not blank and the email contains an @ symbol. */
  public Moviegoer {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
