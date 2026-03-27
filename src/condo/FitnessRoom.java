package condo;

class FitnessRoom extends Room {

    public FitnessRoom(String name) {
        super(name);
    }

    @Override
    public void showDetail() {
        System.out.println("Fitness Room: " + getRoomName());
    }
}

