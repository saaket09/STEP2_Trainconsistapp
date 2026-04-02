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

// Train class using LinkedList + HashSet
class Train {
    String trainName;
    LinkedList<Bogie> bogies;   // maintains order
    HashSet<String> bogieIds;   // ensures uniqueness

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new LinkedList<>();
        bogieIds = new HashSet<>();
    }

    // Add bogie at end (default)
    void addPassengerBogie(PassengerBogie bogie) {
        if (bogieIds.contains(bogie.getId())) {
            System.out.println("Duplicate ID not allowed: " + bogie.getId());
            return;
        }

        bogies.add(bogie);
        bogieIds.add(bogie.getId());
        System.out.println("Bogie added at end: " + bogie.getId());
    }

    // Add bogie at specific position
    void addBogieAtPosition(PassengerBogie bogie, int position) {
        if (bogieIds.contains(bogie.getId())) {
            System.out.println("Duplicate ID not allowed: " + bogie.getId());
            return;
        }

        if (position < 0 || position > bogies.size()) {
            System.out.println("Invalid position!");
            return;
        }

        bogies.add(position, bogie);
        bogieIds.add(bogie.getId());
        System.out.println("Bogie added at position " + position + ": " + bogie.getId());
    }

    // Remove bogie
    void removeBogie(String id) {
        Iterator<Bogie> iterator = bogies.iterator();

        while (iterator.hasNext()) {
            Bogie b = iterator.next();
            if (b.getId().equals(id)) {
                iterator.remove();
                bogieIds.remove(id);
                System.out.println("Bogie removed: " + id);
                return;
            }
        }

        System.out.println("Bogie not found: " + id);
    }

    // Display ordered consist
    void displayConsist() {
        System.out.println("\nTrain: " + trainName);
        System.out.println("Ordered Bogie Sequence:");

        for (Bogie b : bogies) {
            System.out.print(b.getId() + " -> ");
        }
        System.out.println("END");
    }
}

// Main
public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        train.addPassengerBogie(new PassengerBogie("BG101", "Sleeper", 72));
        train.addPassengerBogie(new PassengerBogie("BG102", "AC Chair", 50));

        // Insert at position
        train.addBogieAtPosition(new PassengerBogie("BG103", "First Class", 30), 1);

        // Duplicate test
        train.addPassengerBogie(new PassengerBogie("BG101", "Sleeper", 72));

        train.displayConsist();

        // Remove
        train.removeBogie("BG102");
        train.displayConsist();
    }
}