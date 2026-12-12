package weekendtest12122026;

import java.util.ArrayList; 
import java.util.Scanner;

public class Arraylist {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cities = new ArrayList<>();

        cities.add("Chennai");
        cities.add("Hyderabad");
        cities.add("Bangalore");
        cities.add("Mumbai");
        cities.add("Delhi");

        System.out.println("City List: " + cities);


        System.out.println("Enter city to search:");
        String Arraylist = sc.nextLine();

        if (cities.contains(Arraylist)) {
            System.out.println(Arraylist + " is present in the list.");
        } else {
            System.out.println(Arraylist + " is not present in the list.");
        }

        sc.close();
    }
}

