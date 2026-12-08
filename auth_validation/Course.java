package auth_validation;

public enum Course {
    BSIT("S"),   // S21*** = BSIT
    BSCS("C");   // C21*** = BSCS

    private final String prefix;
    Course(String prefix) { this.prefix = prefix; }
    public String getPrefix() { return prefix; }
}
