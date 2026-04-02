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
    int capacity;

    PassengerBogie(String id, int capacity) {
        super(id);
        this.capacity = capacity;
    }

    @Override
    String getDetails() {
        return "Passenger Bogie [ID=" + id + ", Capacity=" + capacity + "]";
    }

    int getCapacity() {
        return capacity;
    }
}

// Train class
class Train {
    String trainName;
    LinkedHashSet<Bogie> bogies;              // order + uniqueness
    HashMap<String, Integer> capacityMap;     // ID → capacity

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new LinkedHashSet<>();
        capacityMap = new HashMap<>();
    }

    // Add passenger bogie
    void addPassengerBogie(PassengerBogie bogie) {
        if (bogies.add(bogie)) {
            capacityMap.put(bogie.getId(), bogie.getCapacity());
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
                capacityMap.remove(id); // remove from map also
                System.out.println("Bogie removed: " + id);
                return;
            }
        }

        System.out.println("Bogie not found: " + id);
    }

    // Get capacity of a specific bogie
    void getBogieCapacity(String id) {
        if (capacityMap.containsKey(id)) {
            System.out.println("Capacity of " + id + " = " + capacityMap.get(id));
        } else {
            System.out.println("Bogie not found: " + id);
        }
    }

    // Total capacity
    void getTotalCapacity() {
        int total = 0;
        for (int cap : capacityMap.values()) {
            total += cap;
        }
        System.out.println("Total Train Capacity: " + total);
    }

    // Display consist
    void displayConsist() {
        System.out.println("\nTrain: " + trainName);
        for (Bogie b : bogies) {
            System.out.println(b.getDetails());
        }
    }
}

// Main
public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        train.addPassengerBogie(new PassengerBogie("BG101", 72));
        train.addPassengerBogie(new PassengerBogie("BG102", 50));

        // Duplicate test
        train.addPassengerBogie(new PassengerBogie("BG101", 30));

        train.displayConsist();

        // Capacity lookup
        train.getBogieCapacity("BG101");

        // Total capacity
        train.getTotalCapacity();

        // Remove
        train.removeBogie("BG102");
        train.getTotalCapacity();
    }
}