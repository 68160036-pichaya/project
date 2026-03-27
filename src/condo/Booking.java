package condo;

class Booking {
    private Room room;
    private User user;
    private String date;
    private String time;

    public Booking(Room room, User user, String date, String time) {
        this.room = room;
        this.user = user;
        this.date = date;
        this.time = time;
    }

    public void book(String date) {
        this.date = date;
    }

    public void book(String date, String time) {
        this.date = date;
        this.time = time;
    }

    public void showBooking() {
        System.out.println("\u001B[95m﹏﹏﹏﹏﹏ Booking Detail ﹏﹏﹏﹏﹏\u001B[0m");
        System.out.println("    ⟡ User: " + user.name);
        System.out.println("    ⟡ Room: " + room.getRoomName());
        System.out.println("    ⟡ Date: " + date);
        System.out.println("    ⟡ Time: " + time);
        System.out.println("\u001B[95m﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏﹏\u001B[0m");
    }
}

