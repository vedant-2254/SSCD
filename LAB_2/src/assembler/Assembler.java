package assembler;

import java.io.*;

public class Assembler {
    public static void main(String[] args) {
        try {
            // Reading assembly source file
            BufferedReader reader = new BufferedReader(new FileReader("input.asm"));

            // Creating intermediate output file
            BufferedWriter writer = new BufferedWriter(new FileWriter("intermediate.txt"));

            int lc = 0;                 // Location Counter
            boolean isStart = true;    // Flag to handle START line

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // Skip empty lines

                String[] tokens = line.split("\\s+");
                String instr = tokens[0];

                // Get instruction info from OPTAB
                OPTAB.OpInfo op = OPTAB.get(instr);
                if (op == null) {
                    System.out.println("Invalid instruction: " + instr);
                    continue;
                }

                // Build the intermediate code line
                StringBuilder icLine = new StringBuilder();
                icLine.append(op.type).append(",").append(op.opcode).append("\t");

                // Handle operands
                if (instr.equals("START") && isStart) {
                    if (tokens.length > 1) {
                        lc = Integer.parseInt(tokens[1]); // Set LC to starting address
                        icLine.append("-\t").append(tokens[1]);
                    } else {
                        icLine.append("-");
                    }

                    // Write START line with its operand as LC
                    writer.write(tokens[1] + "\t" + icLine.toString());
                    writer.newLine();
                    isStart = false;
                    continue; // skip LC increment for START
                }

                else if (instr.equals("END")) {
                    writer.write("\t" + icLine.toString()); // No LC for END
                    writer.newLine();
                    break; // END ends the program
                }

                else if (instr.equals("ADD")) {
                    icLine.append(tokens[1]).append("\t").append(tokens[2]);
                }

                else if (instr.equals("DS")) {
                    icLine.append("-\t").append(tokens[1]);
                }

                // Write to intermediate file with LC
                writer.write(lc + "\t" + icLine.toString());
                writer.newLine();

                // Increment LC
                if (instr.equals("DS")) {
                    lc += Integer.parseInt(tokens[1]); // space allocation
                } else {
                    lc += 1; // normal instructions take 1 word
                }
            }

            reader.close();
            writer.close();

            System.out.println("Intermediate code with LC written to intermediate.txt");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
