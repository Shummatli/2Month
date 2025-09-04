import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

public class Customer implements Serializable {
    private String customerId;
    private String name;

    private Set<CustomerActivity> activities = new LinkedHashSet<>();

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public Set<CustomerActivity> getActivities() { return activities; }

    @Override
    public String toString() {
        return "Müştəri ID: " + customerId + ", Ad: " + name;
    }
}