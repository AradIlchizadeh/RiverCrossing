package Utilities;

import Core.Config;
import Interfaces.INodeFormatter;

import java.util.ArrayList;

public class NodeFormatter implements INodeFormatter {

    private boolean[] m_state;

    public NodeFormatter(boolean[] state) {
        m_state = state;
    }

    //---[creating string form for printing result]---
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Region 1:\n\n");

        for (int i = 0; i < Config.boatIndex; i++) {
            if (!m_state[i]) {
                result.append("   ").append(Config.itemNames.get(i)).append("\n");
            }
        }

        result.append("\n Region 2:\n\n");

        for (int i = 0; i < Config.boatIndex; i++) {
            if (m_state[i]) {
                result.append("   ").append(Config.itemNames.get(i)).append("\n");
            }
        }

        if (m_state[Config.boatIndex]) {
            result.append("\n boat location ---> \t Region2");
        } else
            result.append("\n boat location ---> \t Region1");

        return result.toString();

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