package Main;

import java.io.*;
import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        BufferedReader br = null;
        BufferedWriter bw = null;

        

        
        try {
            br = new BufferedReader(new FileReader("input.txt"));
            bw = new BufferedWriter(new FileWriter("output.txt"));

            List<String> lines = new ArrayList<>();
            String data;

            // Read all lines
            while ((data = br.readLine()) != null) {
                lines.add(data);
            }

            // Reverse and write
            for (int i = lines.size() - 1; i >= 0; i--) {
                bw.write(lines.get(i));
                bw.newLine(); // newline character
            }

            System.out.println("Reversed successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
                if (bw != null) bw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}