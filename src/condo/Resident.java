package condo;

class Resident extends User {
    public Resident(String name) {
        super(name);
    }

    @Override
	public
    void login() {
    	System.out.println("                                            ");
        System.out.println("\u001B[95m⏔⏔⏔꒰ ❝ " + name +" ❞ ꒱⏔⏔⏔ " +  " logged in ☑ \u001B[0m");
    }
}

