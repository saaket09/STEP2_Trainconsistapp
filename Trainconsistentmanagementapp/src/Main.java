import java.util.*;

abstract class Bogie {
    String id;

    Bogie(String id) {
        this.id = id;
    }

    abstract String getDetails();
}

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

class GoodsBogie extends Bogie {
    String shape;
    String cargoType;

    GoodsBogie(String id, String shape, String cargoType) {
        super(id);
        this.shape = shape;
        this.cargoType = cargoType;
    }

    @Override
    String getDetails() {
        return "Goods Bogie [ID=" + id + ", Shape=" + shape + ", Cargo=" + cargoType + "]";
    }
}

class Train {
    String trainName;
    List<Bogie> bogies;

    Train(String trainName) {
        this.trainName = trainName;
        this.bogies = new ArrayList<>();
    }

    void addBogie(Bogie bogie) {
        bogies.add(bogie);
    }

    void displaySummary() {
        System.out.println("Train Name: " + trainName);
        System.out.println("Total Bogies: " + bogies.size());

        for (Bogie b : bogies) {
            System.out.println(b.getDetails());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Train train = new Train("Express Line");

        train.addBogie(new PassengerBogie("P1", "Sleeper", 72));
        train.addBogie(new PassengerBogie("P2", "AC Chair", 50));
        train.addBogie(new GoodsBogie("G1", "Rectangular", "Coal"));

        train.displaySummary();
    }
}