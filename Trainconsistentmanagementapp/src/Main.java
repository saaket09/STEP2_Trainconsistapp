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

    int getCapacity() {
        return capacity;
    }

    @Override
    String getDetails() {
        return "Passenger Bogie [ID=" + id + ", Capacity=" + capacity + "]";
    }
}

// Comparator for sorting by capacity
class CapacityComparator implements Comparator<PassengerBogie> {
    @Override
    public int compare(PassengerBogie b1, PassengerBogie b2) {
        return b2.getCapacity() - b1.getCapacity(); // Descending order
    }
}

// Train class
class Train {
    String trainName;
    LinkedHashSet<Bogie> bogies;
    HashMap<String, Integer> capacityMap;

    Train(String trainName) {
        this.trainName = trainName;
        bogies = new LinkedHashSet<>();
        capacityMap = new HashMap<>();
    }

    void addPassengerBogie(PassengerBogie bogie) {
        if (bogies.add(bogie)) {
            capacityMap.put(bogie.getId(), bogie.getCapacity());
        }
    }

    // UC7: Sort passenger bogies by capacity
    void sortPassengerBogiesByCapacity() {
        List<PassengerBogie> passengerList = new ArrayList<>();

        // Filter only passenger bogies
        for (Bogie b : bogies) {
            if (b instanceof PassengerBogie) {
                passengerList.add((PassengerBogie) b);
            }
        }

        // Sort using Comparator
        Collections.sort(passengerList, new CapacityComparator());

        System.out.println("\nPassenger Bogies Sorted by Capacity (High → Low):");
        for (PassengerBogie pb : passengerList) {
            System.out.println(pb.getDetails());
        }
    }
}

// Main
public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        train.addPassengerBogie(new PassengerBogie("BG101", 72));
        train.addPassengerBogie(new PassengerBogie("BG102", 56));
        train.addPassengerBogie(new PassengerBogie("BG103", 30));

        // UC7 sorting
        train.sortPassengerBogiesByCapacity();
    }
}