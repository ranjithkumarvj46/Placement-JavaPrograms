class Booking {

    private String guestName;
    private int roomNumber;
    private String[] services;

    Booking(String name, int room, String[] services) {
        guestName = name;
        roomNumber = room;
        this.services = services.clone();
    }

    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println(guestName + " " + roomNumber);
        for (String s : services)
            System.out.println(s);
    }

    public static void main(String[] args) {

        String[] a = {"Spa", "Breakfast"};

        Booking b1 = new Booking("Arun", 101, a);

        a[0] = "Changed";

        String[] x = b1.getServices();
        x[0] = "Changed Again";

        Booking b2 = new Booking(b1);

        b1.display();
        b2.display();
    }
}