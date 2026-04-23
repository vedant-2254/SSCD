package LAB_3;

import java.io.*;
import java.util.*;

public class Pass2 {
    public static void main(String[] args) throws IOException {
        BufferedReader icReader = new BufferedReader(new FileReader("IC.txt"));
        BufferedReader symtabReader = new BufferedReader(new FileReader("SYMTAB.txt"));
        BufferedWriter outputWriter = new BufferedWriter(new FileWriter("output.txt"));

        Map<String, String> symtab = new HashMap<>();

        // Load symbol table
        String line;
        while ((line = symtabReader.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length == 2) {
                symtab.put(parts[0], parts[1]);
            }
        }

        // Process Intermediate Code
        while ((line = icReader.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");

            if (parts.length < 2) continue;

            String lc = parts[0];
            String opcodeField = parts[1];

            if (opcodeField.contains("AD")) continue;

            // Data loading
            if (opcodeField.contains("DL")) {
                String constant = parts[2].replaceAll("[^0-9]", "");
                outputWriter.write(lc + "\t00\t0\t" + constant + "\n");
            }

            // Instruction set
            else if (opcodeField.contains("IS")) {
                String opcode = opcodeField.replaceAll("[^0-9]", "");
                String reg = parts[2].replaceAll("[^0-9]", "0");

                String symbolKey = "";
                if (parts.length > 3) {
                    symbolKey = parts[3].replaceAll("[^a-zA-Z0-9]", "");
                }
                String address = symtab.getOrDefault(symbolKey, "000");

                outputWriter.write(lc + "\t" + opcode + "\t" + reg + "\t" + address + "\n");
            }
        }

        icReader.close();
        symtabReader.close();
        outputWriter.close();
        System.out.println("Pass 2 completed. Machine code generated in output.txt");
    }
}
