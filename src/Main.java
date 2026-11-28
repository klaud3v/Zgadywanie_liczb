import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int liczba = scanner.nextInt();

        while(liczba != 0){
            System.out.println("Nie zgadłeś!");
            liczba = scanner.nextInt();
        }

        System.out.println("Zgadłeś! Zamykam Program.");

        }
    }
