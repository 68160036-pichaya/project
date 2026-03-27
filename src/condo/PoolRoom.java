package condo;

class PoolRoom extends Room {

    public PoolRoom(String name) {
        super(name);
    }

    @Override
    public void showDetail() {
        System.out.println("Pool Room: " + getRoomName());
    }
}