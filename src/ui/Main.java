package ui;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("1 - CLI");
        System.out.println("2 - GUI");
        System.out.print("Choose: ");
        Scanner sc = new Scanner(System.in);
        int mode = sc.nextInt();
        if(mode == 1){
            new CLIMenu().start();
        }else{
            new GUIMenu().show();
        }
    }
}