package slip;

import java.util.Scanner;

class Continent {
    String cont;

    Continent(String cont) {
        this.cont = cont;
    }
}

class Country extends Continent {
    protected String con; 

    Country(String cont, String con) {
        super(cont);
        this.con = con;
    }
}

class State extends Country {
    String st, place;

    State(String cont, String con, String st, String place) {
        super(cont, con);
        this.st = st;
        this.place = place;
    }

    void display() {
        System.out.println("Continent: " + cont);
        System.out.println("Country: " + con);
        System.out.println("State: " + st);
        System.out.println("Place: " + place);
    }
}

public class s41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the continent, country, state, place:");

        String cont = sc.nextLine();
        String con = sc.nextLine();
        String st = sc.nextLine();
        String place = sc.nextLine();

        State s = new State(cont, con, st, place);
        s.display();
    }
}
