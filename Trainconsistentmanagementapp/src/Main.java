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

// Train class with ArrayList operations
class Train {
    String trainName;
    ArrayList<Bogie> bogies;

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new ArrayList<>();
    }

    // Add Passenger Bogie
    void addPassengerBogie(PassengerBogie bogie) {
        bogies.add(bogie);
        System.out.println("Bogie added: " + bogie.getId());
    }

    // Remove Bogie by ID
    void removeBogie(String id) {
        Iterator<Bogie> iterator = bogies.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Bogie b = iterator.next();
            if (b.getId().equals(id)) {
                iterator.remove();
                System.out.println("Bogie removed: " + id);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Bogie not found: " + id);
        }
    }

    // Check if bogie exists
    void checkBogieExists(String id) {
        for (Bogie b : bogies) {
            if (b.getId().equals(id)) {
                System.out.println("Bogie exists: " + id);
                return;
            }
        }
        System.out.println("Bogie does NOT exist: " + id);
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
        train.addPassengerBogie(new PassengerBogie("P1", "Sleeper", 72));
        train.addPassengerBogie(new PassengerBogie("P2", "AC Chair", 50));

        // Display
        train.displaySummary();

        // Check existence
        train.checkBogieExists("P1");
        train.checkBogieExists("P3");

        // Remove bogie
        train.removeBogie("P1");

        // Display after removal
        train.displaySummary();
    }
}