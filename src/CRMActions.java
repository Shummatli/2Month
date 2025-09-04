import java.io.*;
import java.util.LinkedList;
import java.util.List;

public class CRMActions<T extends Serializable> {
    private List<T> dataStore = new LinkedList<>();

    public void addData(T data) {
        dataStore.add(data);
    }

    public void displayData() {
        if (dataStore.isEmpty()) {
            System.out.println("Heç bir məlumat tapılmadı.");
            return;
        }
        dataStore.forEach(System.out::println);
    }

    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(dataStore);
            System.out.println("Məlumatlar " + filename + " faylına uğurla yazıldı.");
        } catch (IOException e) {
            System.err.println("Məlumatları fayla yaza bilmədi: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            dataStore = (List<T>) ois.readObject();
            System.out.println("Məlumatlar " + filename + " faylından uğurla oxundu.");
        } catch (FileNotFoundException e) {
            System.err.println("Fayl tapılmadı: " + filename);
        } catch (IOException e) {
            System.err.println("Məlumatları fayldan oxuya bilmədi: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("Fayldakı sinif tapılmadı: " + e.getMessage());
        }
    }

    public List<T> getDataStore() {
        return dataStore;
    }
}