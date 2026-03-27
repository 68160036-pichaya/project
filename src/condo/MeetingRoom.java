package condo;

class MeetingRoom extends Room {

    public MeetingRoom(String name) {
        super(name);
    }

    @Override
    public void showDetail() {
        System.out.println("Meeting Room: " + getRoomName());
    }
}

