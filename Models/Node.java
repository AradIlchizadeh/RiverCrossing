package Models;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private boolean[] m_state;
    private Node m_fatherNode;


    public Node(boolean[] state, Node fatherNode) {
        m_state = state.clone();
        m_fatherNode = fatherNode;
    }

    public boolean[] getState() {
        return m_state.clone();
    }

    public Node getFatherNode() {
        return m_fatherNode;
    }

    public String toString() {
        ArrayList<String> membersName = new ArrayList<>(List.of("father", "mother", "boy1", "boy2", "girl1", "girl2", "boat"));
        ArrayList<String> onLeft = new ArrayList<>();
        ArrayList<String> onRight = new ArrayList<>();

        for (int i = 0; i < 7; i++) {
            if (m_state[i]) {
                onRight.add(membersName.get(i));
            } else {
                onLeft.add(membersName.get(i));
            }
        }

        return "Left : " + onLeft + "Right: " + onRight;

    }

    public int toNumber() {
        int number = 0;

        for (int i = 0; i < m_state.length; i++) {
            if (m_state[i]) {
                number |= (1 << i);
            }
        }

        return number;
    }


    public Node Clone() {
        return new Node(m_state,m_fatherNode);
    }
}