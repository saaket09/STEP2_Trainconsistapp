import java.util.*;

// Base class
abstract class Bogie {
    String id;

    Bogie(String id) {
        this.id = id;
    }

    String getId() {
        return id;
    }

    // IMPORTANT: define equality based on ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Bogie)) return false;
        Bogie other = (Bogie) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    abstract String getDetails();
}

// Passenger Bogie
class PassengerBogie extends Bogie {
    String type;
    int capacity;

    PassengerBogie(String id, String type, int capacity) {
        super(id);
        this.type = type;
        this.capacity = capacity;
    }

    @Override
    String getDetails() {
        return "Passenger Bogie [ID=" + id + ", Type=" + type + ", Capacity=" + capacity + "]";
    }
}

// Train class using LinkedHashSet
class Train {
    String trainName;
    LinkedHashSet<Bogie> bogies; // preserves order + uniqueness

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new LinkedHashSet<>();
    }

    // Add bogie
    void addPassengerBogie(PassengerBogie bogie) {
        if (bogies.add(bogie)) {
            System.out.println("Bogie added: " + bogie.getId());
        } else {
            System.out.println("Duplicate ID not allowed: " + bogie.getId());
        }
    }

    // Remove bogie
    void removeBogie(String id) {
        Iterator<Bogie> iterator = bogies.iterator();

        while (iterator.hasNext()) {
            Bogie b = iterator.next();
            if (b.getId().equals(id)) {
                iterator.remove();
                System.out.println("Bogie removed: " + id);
                return;
            }
        }

        System.out.println("Bogie not found: " + id);
    }

    // Display consist in order
    void displayConsist() {
        System.out.println("\nTrain: " + trainName);
        System.out.println("Bogie Sequence:");

        for (Bogie b : bogies) {
            System.out.print(b.getId() + " -> ");
        }
        System.out.println("END");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        train.addPassengerBogie(new PassengerBogie("BG101", "Sleeper", 72));
        train.addPassengerBogie(new PassengerBogie("BG102", "AC Chair", 50));

        // Duplicate test
        train.addPassengerBogie(new PassengerBogie("BG101", "First Class", 30));

        train.displayConsist();

        // Remove
        train.removeBogie("BG102");
        train.displayConsist();
    }
}