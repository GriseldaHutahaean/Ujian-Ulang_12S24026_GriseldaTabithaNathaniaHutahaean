package smartwallet.driver;

import smartwallet.model.Account;
import java.util.*;

public class Driver{
    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in); //membaca inputan
        LinkedHashMap<String, Account> account = new LinkedHashMap<>(); //menerima banyak inputan objek


        while(true){
            String input = scanner.nextline(); //membaca satu baris inputan

            if(input.equals("---")){ //mengecek apakah inputan nya triple dash 
                break;
            }
            String[] parts = input.split("#"); //membaca inputan yang dipisah dengan #

            if (parts[0].equals("create-account")){ //membaca per bagian yang di separasikan #
            String username = parts[1];
            String name = parts[2];
            String type = parts[3];

            Account acc = new Account(name,username,type, balance); //membuat akun baru 
            account.put(username, acc); //menyimpan objek baru pada linklhasehmap
        }

        }

        for (Account acc : account.values()){
            System.out.println(acc);
        }
        

    }
}