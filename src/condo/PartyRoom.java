package condo;

class PartyRoom extends Room {

    public PartyRoom(String name) {
        super(name);
    }

    @Override
    public void showDetail() {
        System.out.println("Party Room: " + getRoomName());
    }
}
