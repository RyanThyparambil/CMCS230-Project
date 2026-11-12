public interface IdentifiedObject {
    boolean match(IdentifiedObject other);
    boolean isLessThan(IdentifiedObject other);
}