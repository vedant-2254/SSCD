package assembler;

import java.util.HashMap;
import java.util.Map;

public class OPTAB {
    public static class OpInfo {
        String type;
        String opcode;

        OpInfo(String type, String opcode) {
            this.type = type;
            this.opcode = opcode;
        }
    }

    public static final Map<String, OpInfo> optab = new HashMap<>();

    static {
        optab.put("START", new OpInfo("AD", "01"));
        optab.put("ADD", new OpInfo("IS", "01"));
        optab.put("DS", new OpInfo("DL", "01"));
        optab.put("END", new OpInfo("AD", "02"));
    }

    public static OpInfo get(String mnemonic) {
        return optab.get(mnemonic);
    }
}
