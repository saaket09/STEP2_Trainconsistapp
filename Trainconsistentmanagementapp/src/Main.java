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

// Train class with HashSet for uniqueness
class Train {
    String trainName;
    ArrayList<Bogie> bogies;
    HashSet<String> bogieIds; // NEW: to track unique IDs

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new ArrayList<>();
        bogieIds = new HashSet<>();
    }

    // Add Passenger Bogie with uniqueness check
    void addPassengerBogie(PassengerBogie bogie) {
        if (bogieIds.contains(bogie.getId())) {
            System.out.println("Duplicate Bogie ID not allowed: " + bogie.getId());
            return;
        }

        bogies.add(bogie);
        bogieIds.add(bogie.getId());
        System.out.println("Bogie added: " + bogie.getId());
    }

    // Remove Bogie
    void removeBogie(String id) {
        Iterator<Bogie> iterator = bogies.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Bogie b = iterator.next();
            if (b.getId().equals(id)) {
                iterator.remove();
                bogieIds.remove(id); // IMPORTANT: remove from set also
                System.out.println("Bogie removed: " + id);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Bogie not found: " + id);
        }
    }

    // Display summary
    void displaySummary() {
        System.out.println("\nTrain Name: " + trainName);
        System.out.println("Total Bogies: " + bogies.size());

        for (Bogie b : bogies) {
            System.out.println(b.getDetails());
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        // Adding bogies
        train.addPassengerBogie(new PassengerBogie("BG101", "Sleeper", 72));
        train.addPassengerBogie(new PassengerBogie("BG102", "AC Chair", 50));

        // Attempt duplicate
        train.addPassengerBogie(new PassengerBogie("BG101", "First Class", 30));

        train.displaySummary();

        // Remove and re-add test
        train.removeBogie("BG101");
        train.addPassengerBogie(new PassengerBogie("BG101", "First Class", 30));

        train.displaySummary();
    }
}