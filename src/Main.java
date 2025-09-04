import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        CRMActions<Customer> crmSystem = new CRMActions<>();
        String filename = "2Month";

        crmSystem.loadFromFile(filename);


        if (crmSystem.getDataStore().isEmpty()) {

            Customer customer1 = new Customer("C001", "Əli Əliyev");
            Customer customer2 = new Customer("C002", "Vüqar Quliyev");

            crmSystem.addData(customer1);
            crmSystem.addData(customer2);
            System.out.println("Yeni müştərilər əlavə edildi.");
        }

        ArrayList<String> activityTypes = new ArrayList<>();
        activityTypes.add("Zəng");
        activityTypes.add("E-poçt");
        activityTypes.add("Görüş");

        String targetCustomerId = "C001";
        Optional<Customer> foundCustomer = crmSystem.getDataStore().stream()
                .filter(c -> c.getCustomerId().equals(targetCustomerId))
                .findFirst();

        if (foundCustomer.isPresent()) {
            Customer customer = foundCustomer.get();
            System.out.println("\n" + customer.getName() + " üçün fəaliyyət əlavə edilir:");

            customer.getActivities().add(new CustomerActivity("Zəng", LocalDateTime.of(2025, 9, 3, 10, 0), "Məhsul haqqında məlumat zəngi"));
            customer.getActivities().add(new CustomerActivity("E-poçt", LocalDateTime.of(2025, 9, 3, 14, 30), "Təklif göndərildi"));
            customer.getActivities().add(new CustomerActivity("Görüş", LocalDateTime.of(2025, 9, 4, 11, 0), "Məhsulun təqdimatı"));
            customer.getActivities().add(new CustomerActivity("Zəng", LocalDateTime.of(2025, 9, 4, 16, 45), "Növbəti addımlar haqqında danışıq"));


            boolean addedAgain = customer.getActivities().add(new CustomerActivity("Zəng", LocalDateTime.of(2025, 9, 3, 10, 0), "Məhsul haqqında məlumat zəngi"));
            System.out.println("Təkrar fəaliyyət əlavə olundumu? " + (addedAgain ? "Bəli" : "Xeyr"));


            System.out.println("\n" + customer.getName() + " fəaliyyət tarixçəsi:");
            customer.getActivities().stream()
                    .sorted(Comparator.comparing(CustomerActivity::getTimestamp))
                    .forEach(System.out::println);

        } else {
            System.out.println("Müştəri " + targetCustomerId + " tapılmadı.");
        }

        crmSystem.saveToFile(filename);
    }
}