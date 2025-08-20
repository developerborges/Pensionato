package Application;


import Entities.Rent;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Rent[] rooms = new Rent[10];

        //verificando quantos quartos vão ser alugados
        System.out.print("How many rooms will be rented? ");
        int quantidadeQuartos = sc.nextInt();
        sc.nextLine();


        //loop para pegar as informações dos hospedes e alocar no array
        for (int i = 0; i < quantidadeQuartos; i++){
            System.out.println("Rent #" +(i+1)+": ");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Room: ");
            int roomNumber = sc.nextInt();
            sc.nextLine();
            System.out.println("");

            rooms[roomNumber] = new Rent(name, email);
        }
        System.out.println("Busy rooms: ");

        //verificando quais quartos estão alugados
        for (int i =0; i < 10; i++){
            if (rooms[i] != null){
                System.out.println(i+": "+rooms[i].toString());
            }
        }

        sc.close();
    }
}