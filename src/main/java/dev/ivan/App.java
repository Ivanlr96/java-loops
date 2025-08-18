package dev.ivan;

import java.util.List;
public class App {
    public static void main(String[] args) {
        Loops loops = new Loops();
        List<String> table = loops.generateTimesTable(5);
        System.out.println(String.join("\n", table));
        


    }
}
