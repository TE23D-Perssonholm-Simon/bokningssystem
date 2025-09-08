import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        boolean[] booked = new boolean[20];
        int[] personnummer = new int[20];
        String[] namn = new String[20];
        Scanner scanner = new Scanner(System.in);
        mainLoop(scanner, booked, personnummer, namn);
    }

    public static void mainLoop(Scanner scanner, boolean[] booked, int[] personnummer, String[] namn) {
        while (true) {
            System.out.println("1. book seat");
            System.out.println("2 number of empty seats");
            System.out.println("3 profit");
            System.out.println("4 find user");
            System.out.println("5 remove booking");
            System.out.println("6 display sorted");
            System.out.println("Exit");
            switch (scanner.nextLine()) {
                case "1":
                    bookProcess(booked, personnummer, namn, scanner);
                    break;
                case "2":
                    System.out.println(getEmpty(booked));
                    break;
                case "3":
                    System.out.println(getProfit(booked));
                    break;
                case "4":
                    findUser(booked, personnummer, namn, scanner);
                    break;
                case "5":
                    removeBooking(booked, namn, personnummer, scanner);
                    break;
                case "6":
                    displaySorted(booked, personnummer, namn);
                    break;
                case "Exit":
                    return;

            }
        }
    }

    static void findUser(boolean[] booked, int[] personnummer, String[] namn, Scanner scanner) {
        int plats = -1;
        while (true) {
            System.out.println("1. find by personnummer");
            System.out.println("2. find by name");
            System.out.println("Exit");
            switch (scanner.nextLine()) {
                case "1":
                    plats = findByPersonnummmer(booked, personnummer, scanner);
                    if (plats == -1) {
                        System.out.println("No user found");
                    } else {
                        System.out.println(plats);
                    }
                    break;
                case "2":
                    plats = findByName(booked, namn, scanner);
                    if (plats == -1) {
                        System.out.println("No user found");
                    } else {
                        System.out.println(plats);
                    }
                    break;
                case "Exit":
                    return;
                default:
                    System.out.println("write 1 or 2");
                    break;
            }
        }

    }

    static int findByPersonnummmer(boolean[] booked, int[] personnummer, Scanner scanner) {
        int personnummret = 0;
        while (true) {
            try {
                String temp = scanner.nextLine();
                personnummret = Integer.parseInt(temp);
                break;
            } catch (Exception e) {
                System.out.println("write a number");
            }
        }
        for (int i = 0; i < booked.length; i++) {
            if (booked[i] && personnummer[i] == personnummret) {
                return i;
            }
        }
        return -1;
    }

    static int findByName(boolean[] booked, String[] namn, Scanner scanner) {
        String name = scanner.nextLine();
        for (int i = 0; i < 20; i++) {
            if (booked[i] && name.equals(namn[i])) {
                return i;
            }
        }
        return -1;
    }

    static void bookProcess(boolean[] booked, int[] personnummer, String[] namn, Scanner scanner) {
        int seatnr = ChooseSeat(booked, scanner);
        if (seatnr == -1) {
            return;
        }
        bookTheseat(seatnr, booked, personnummer, namn, scanner);
    }

    static void bookTheseat(int seatnr, boolean[] booked, int[] personnummer, String[] namn, Scanner scanner) {
        System.out.println("Write name");
        String name = scanner.nextLine();
        System.out.println("write personnummer");
        int personnummret;
        while (true) {
            try {
                String temp = scanner.nextLine();
                personnummret = Integer.parseInt(temp);
                break;
            } catch (Exception e) {
                System.out.println("only numbers");
            }
        }
        booked[seatnr] = true;
        personnummer[seatnr] = personnummret;
        namn[seatnr] = name;
    }

    static int ChooseSeat(boolean[] booked, Scanner scanner) {
        System.out.println("1. first empty");
        System.out.println("2. window seat");
        System.out.println("3. return");
        while (true) {
            int spot = -1;
            switch (scanner.nextLine()) {
                case "1":
                    spot = getFirstSeat(booked);
                    break;
                case "2":
                    spot = getWindowSeat(booked);
                    break;
                case "3":
                    return -1;
                default:
                    System.out.println("write 1 or 2 or 3");
                    continue;
            }
            if (spot == -1) {
                System.out.println("none available");
                continue;
            }
            return spot;
        }

    }

    static int getFirstSeat(boolean[] booked) {
        for (int i = 0; i < 20; i++) {
            if (!booked[i])
                return i;
        }
        return -1;
    }

    static int getWindowSeat(boolean[] booked) {
        for (int i = 0; i < 20; i += 4) {
            if (!booked[i])
                return i;
        }
        for (int i = 3; i < 20; i += 4) {
            if (!booked[i])
                return i;
        }
        return -1;
    }

    static int getProfit(boolean[] booked) {
        int nrbought = 20 - getEmpty(booked);
        return nrbought * 300;
    }

    static int getEmpty(boolean[] booked) {
        int nr = 0;
        for (int i = 0; i < booked.length; i++) {
            if (!booked[i]) {
                nr++;
            }
        }
        return nr;
    }

    static void removeBooking(boolean[] booked, String[] namn, int[] personnummer, Scanner scanner) {
        System.out.println("Remove booking");
        System.out.println("1 with name");
        System.out.println("2 with personnummer");
        System.out.println("Exit");
        int plats = -1;
        switch (scanner.nextLine()) {
            case "1":
                plats = findByName(booked, namn, scanner);
                break;
            case "2":
                plats = findByPersonnummmer(booked, personnummer, scanner);
            case "Exit":
                return;
            default:
                break;
        }
        if(plats == -1){
            return;
        }
        booked[plats] = false;
        namn[plats] = "";
        personnummer[plats] = 0;  
    }
    static void displaySorted(boolean[] booked, int[] personnummer, String[] namn){
        int[] arr = sortByAge(booked, personnummer);
        displayFromArr(personnummer, namn, arr);
    }
    static int[] sortByAge(boolean[] booked,int[] personnummer){
        int nrOcc = 20-getEmpty(booked);
        int[] ret = new int[nrOcc];
        int reti = 0;
        for(int i = 0; i< booked.length;i++){
            if(booked[i]){
                ret[reti++] = i;
            }
        }
        for(int i = 0; i< ret.length;i++){
            int temp = ret[i];
            for(int j = i; j > 0; j--){
                if(personnummer[ret[j]] < personnummer[ret[j-1]]){
                    ret[j] = ret[j-1];
                    ret[j-1] = temp;
                }
                ret[j-1] = temp;
            }
        }
        return ret;
    }
    static void displayFromArr(int[] personnummer, String[] namn, int[] indexes){
        for(int i = 0; i< indexes.length; i++){
            System.out.println(namn[indexes[i]] +" " +personnummer[indexes[i]] + " plats " + indexes[i]);
        }
    }

}
