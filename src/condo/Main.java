package condo;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
			ArrayList<Booking> bookings = new ArrayList<>();
			
			System.out.println("\u001B[95m∘₊✧════════════════════════════════════════════════════════════════════════✧₊∘");
			System.out.println("*ੈ✩‧₊˚༺ Welcome to the Condo Facility Booking System\u001B[95m *ੈ✩‧₊˚༺ ");
			System.out.println("∘₊✧════════════════════════════════════════════════════════════════════════✧₊∘\u001B[0m");        
			System.out.print("    ✦ Enter your username: ");
			String name = sc.nextLine();
			

			while (true) {
			    System.out.print("    ✦ Enter your password: ");
			   int password = sc.nextInt();

			    if (password == 777) {
			        System.out.println("\u001B[32m      Login successful! ✔\u001B[0m");
			        break;
			    } else {
			        System.out.println("\u001B[91m      Wrong password! Try again ❌\u001B[0m");
			    }
			}
			sc.nextLine();
			System.out.println("\u001B[95m∘₊✧════════════════════════════════════════════════════════════════════════✧₊∘\u001B[0m");

			
			Resident user = new Resident(name);
			user.login();

			while (true) {
				System.out.println("\n    1. Book Room");
				System.out.println("    2. Show Bookings");
				System.out.println("    3. Exit");
				System.out.print("Choose: ");
				int choice = sc.nextInt();
				sc.nextLine();


			    if (choice == 1) {
			    	System.out.println("\u001B[95m⫘⫘⫘ Select Room ⫘⫘⫘\u001B[0m");
			    	System.out.println("    1.Meeting ✿ ");
			    	System.out.println("    2.Fitness ★ ");
			    	System.out.println("    3.Party Room ♪ ");
			    	System.out.println("    4.Pool Room ⚚");
			        System.out.print("Choose: ");
			        int type = sc.nextInt();
			    	sc.nextLine();

			        Room room = null;

			    if (type == 1) {
			    	room = new MeetingRoom("Meeting Room");
			    } else if (type == 2) {
			    	room = new FitnessRoom("Fitness Room");
			    } else if (type == 3) {
			    	room = new PartyRoom("Party Room");
			    } else if (type == 4) {
			    	room = new PoolRoom("Pool Room");
			    }else {
			    	System.out.println("☘︎ Room not found ☘︎");
			    	continue; 
			    	}
			    
			        System.out.print("    Enter date (DD/MM) :");
			        String date = sc.nextLine();
			        System.out.print("    Enter time (xx.xx) : ");
			        String time = sc.nextLine();

			        Booking booking = new Booking(room, user, date, time);
			        bookings.add(booking);

			        System.out.println("\u001B[32mBooking successful!\u001B[0m");
			    
			} else if (choice == 2) {

			    if (bookings.isEmpty()) {
			        System.out.println("\u001B[91mNo bookings yet\u001B[0m");
			    } else {
			        for (Booking b : bookings) {
			            b.showBooking();
			        }
			    }

			} else if (choice == 3) {

			        System.out.println("\u001B[95mThank you! Enjoy your booked room! ദ്ദി(˵ •̀ ᴗ - ˵ ) ✧\u001B[0m");
			        break;
			    }
			    }
		}
        }
    }



