import java.io.*;
import java.util.*;

public class Pass1 {

    static class MNTEntry {
        String name;
        int mdtIndex;
        int formalParameterCount;

        MNTEntry(String name, int mdtIndex, int formalParameterCount) {
            this.name = name;
            this.mdtIndex = mdtIndex;
            this.formalParameterCount = formalParameterCount;
        }
    }

    public static void main(String[] args) {
        List<MNTEntry> mnt = new ArrayList<>();
        List<String> mdt = new ArrayList<>();
        List<String> ala = new ArrayList<>(); // Formal Argument List Array

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            boolean isMacroDef = false;
            int mdtIndex = 0;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.equalsIgnoreCase("MACRO")) {
                    isMacroDef = true;
                    line = br.readLine().trim(); // Read the macro name line

                    // Handle macro name and parameters
                    String[] parts = line.split("\\s+");
                    String macroName = parts[0];
                    ala.clear();

                    if (parts.length > 1) {
                        String[] formalParams = parts[1].split(",");
                        for (String param : formalParams) {
                            ala.add(param.trim());
                        }
                    }

                    // Add to MNT and set MDT index
                    mnt.add(new MNTEntry(macroName, mdtIndex, ala.size()));
                    mdt.add(line);
                    mdtIndex++;
                    continue;
                }

                if (line.equalsIgnoreCase("MEND")) {
                    isMacroDef = false;
                    mdt.add("MEND");
                    mdtIndex++;
                    continue;
                }

                if (isMacroDef) {
                    // Replace formal parameters with positional notation
                    for (int i = 0; i < ala.size(); i++) {
                        line = line.replace(ala.get(i), "#" + (i + 1));
                    }
                    mdt.add(line);
                    mdtIndex++;
                }
            }

            // Print MNT
            System.out.println("----- MACRO NAME TABLE (MNT) -----");
            System.out.printf("%-10s %-10s %-10s%n", "Name", "MDT Index", "Param Count");
            System.out.println("----------------------------------");
            for (MNTEntry entry : mnt) {
                System.out.printf("%-10s %-10d %-10d%n", entry.name, entry.mdtIndex, entry.formalParameterCount);
            }

            // Print MDT
            System.out.println("\n----- MACRO DEFINITION TABLE (MDT) -----");
            System.out.printf("%-5s %-20s%n", "Index", "Statement");
            System.out.println("-------------------------");
            for (int i = 0; i < mdt.size(); i++) {
                System.out.printf("%-5d %-20s%n", i, mdt.get(i));
            }

            // ✅ Save MNT to file
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("mnt.txt"))) {
                for (MNTEntry entry : mnt) {
                    bw.write(entry.name + " " + entry.mdtIndex + " " + entry.formalParameterCount);
                    bw.newLine();
                }
            }

            // ✅ Save MDT to file
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("mdt.txt"))) {
                for (String stmt : mdt) {
                    bw.write(stmt);
                    bw.newLine();
                }
            }

            System.out.println("\nMNT and MDT also saved to mnt.txt and mdt.txt");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
