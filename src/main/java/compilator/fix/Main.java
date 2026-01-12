package compilator.fix;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static compilator.fix.FixClass.fix;

public class Main {
    public static void main(String[] args){
        byte[] in = null;

        try {
            in = Files.readAllBytes(Path.of(args[0]));
        } catch (IOException e) {
            System.out.println("Error with reading .class file.");
        }

        byte[] out = fix(in);

        try {
            Files.write(Path.of(args[1]), out);
        } catch (IOException e) {
            System.out.println("Error with writing to .class file.");
        }
    }
}
