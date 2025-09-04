import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class CustomerActivity implements Serializable {
    private String type;
    private LocalDateTime timestamp;
    private String description;

    public CustomerActivity(String type, LocalDateTime timestamp, String description) {
        this.type = type;
        this.timestamp = timestamp;
        this.description = description;
    }

    public String getType() {
        return type; }
    public LocalDateTime getTimestamp() {
        return timestamp; }
    public String getDescription() {
        return description; }

    @Override
    public String toString() {
        return "Tarix: " + timestamp + ", Tip: " + type + ", Təsvir: " + description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomerActivity that = (CustomerActivity) o;
        return Objects.equals(type, that.type) &&
                Objects.equals(timestamp, that.timestamp) &&
                Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, timestamp, description);
    }
}