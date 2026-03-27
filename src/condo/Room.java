package condo;

class Room {
    private String roomName;

    public Room(String roomName) {
        this.roomName = roomName;
    }
    public String getRoomName() {
        return roomName;
    }

    public void showDetail() {
        System.out.println("Room: " + roomName);
    }
}


