package Utilities;

import Core.Config;
import Interfaces.INode;
import Interfaces.INodeFormatter;

public class NodeFormatter implements INodeFormatter {

    private boolean[] m_state;

    public NodeFormatter(boolean[] state) {
       m_state = state;
    }

    //---[creating string form for printing result]---
    public String toString() {
        String result = "Region 1:\n\n";

        for (int i = 0; i < Config.boatIndex; i++) {
            if (!m_state[i]) {
                result = result + "   " + Config.membersName.get(i) + "\n";
            }
        }

        result += "\n Region 2:\n\n";

        for (int i = 0; i < Config.boatIndex; i++) {
            if (m_state[i]) {
                result = result + "   " + Config.membersName.get(i) + "\n";
            }
        }

        if (m_state[Config.boatIndex]) {
            result = result + "\n boat location ---> \t Region2";
        } else
            result = result + "\n boat location ---> \t Region1";

        return result;

    }

    //---[converting array to num]---
    public int toNumber() {
        int number = 0;

        for (int i = 0; i < Config.itemsCount; i++) {
            if (m_state[i]) {
                number |= (1 << i);
            }
        }

        return number;
    }



}
