import java.io.*;
import java.util.*;

public class Pass2 {

    static class MNTEntry {
        String name;
        int mdtIndex;
        int paramCount;

        MNTEntry(String name, int mdtIndex, int paramCount) {
            this.name = name;
            this.mdtIndex = mdtIndex;
            this.paramCount = paramCount;
        }
    }

    public static void main(String[] args) {
        List<MNTEntry> mnt = new ArrayList<>();
        List<String> mdt = new ArrayList<>();

        // -------- Load MNT and MDT from Pass1 outputs --------
        try (BufferedReader br = new BufferedReader(new FileReader("mnt.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\s+");
                if (parts.length == 3 && !parts[0].equalsIgnoreCase("Name")) {
                    mnt.add(new MNTEntry(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading MNT: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader("mdt.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                mdt.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Error reading MDT: " + e.getMessage());
        }

        // -------- Process input again for expansion --------
        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            List<String> output = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.equalsIgnoreCase("MACRO") || line.equalsIgnoreCase("MEND")) 
                    continue; // skip macro definitions

                String[] parts = line.split("\\s+", 2);
                String macroCall = parts[0];

                // Check if this is a macro call
                Optional<MNTEntry> entryOpt = mnt.stream()
                        .filter(m -> m.name.equalsIgnoreCase(macroCall))
                        .findFirst();

                if (entryOpt.isPresent()) {
                    MNTEntry entry = entryOpt.get();

                    // Build Actual ALA
                    List<String> alaActual = new ArrayList<>();
                    if (parts.length > 1) {
                        String[] actuals = parts[1].split(",");
                        for (String a : actuals) alaActual.add(a.trim());
                    }

                    // Expand using MDT
                    int idx = entry.mdtIndex + 1; // skip header
                    while (!mdt.get(idx).equalsIgnoreCase("MEND")) {
                        String expandedLine = mdt.get(idx);
                        for (int i = 0; i < alaActual.size(); i++) {
                            expandedLine = expandedLine.replace("#" + (i + 1), alaActual.get(i));
                        }
                        output.add(expandedLine);
                        idx++;
                    }

                } else {
                    output.add(line); // normal statement
                }
            }

            // Print expanded code
            System.out.println("----- EXPANDED CODE -----");
            for (String outLine : output) {
                System.out.println(outLine);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
