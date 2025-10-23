package lab2.task1;
import java.util.*;

public class Vertex {
    private final String name;
    private final int value;

    public Vertex(final String name, final int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name + "(" + value + ")";
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vertex)) return false;
        final Vertex other = (Vertex) obj;
        return Objects.equals(name, other.name) && value == other.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, value);
    }
}
