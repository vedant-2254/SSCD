#include <iostream>
#include <fstream>
#include <sstream>
#include <map>
#include <string>
using namespace std;

int main() {
    ifstream fin("asm.txt");
    ofstream ic("IC.txt");
    ofstream sym("symtab.txt");

    if (!fin) {
        cout << "Cannot open asm.txt\n";
        return 0;
    }

    map<string,string> AD = {{"START","01"},{"END","02"}};
    map<string,string> IS = {{"ADD","01"},{"SUB","04"},{"MOVEM","05"}};
    map<string,string> DL = {{"DC","01"},{"DS","02"}};
    map<string,int> REG = {{"AREG",1},{"BREG",2},{"CREG",3}};

    map<string,int> SYMTAB;
    string label, opcode, op1, op2;
    int LC = 0, start = 0;

    ic << "Intermediate Code:\n";

    string line;
    while (getline(fin, line)) {
        if (line.empty()) continue;
        stringstream ss(line);
        ss >> label;

        if (label == "START") {
            ss >> start;
            LC = start;
            ic << LC << " (AD," << AD["START"] << ") (C," << start << ")\n";
            continue;
        }

        ss >> opcode;
        if (opcode == "") continue;

        // Declarative statements
        if (opcode == "DC" || opcode == "DS") {
            SYMTAB[label] = LC;
            string val; ss >> val;
            ic << LC << " (DL," << DL[opcode] << ") (C," << val << ")\n";
            if (opcode == "DC") LC++;
            else LC += stoi(val);
            continue;
        }

        // Imperative statements
        if (opcode == "END") {
            ic << LC << " (AD," << AD["END"] << ")\n";
            break;
        }

        ss >> op1 >> op2;
        ic << LC << " (IS," << IS[opcode] << ") (" << REG[op1] << ") (S," << op2 << ")\n";
        LC++;
    }

    sym << "Symbol Table:\n";
    for (auto &it : SYMTAB)
        sym << it.first << "\t" << it.second << "\n";

    cout << "Pass 1 completed. Files generated: IC.txt and symtab.txt\n";
    return 0;
}
