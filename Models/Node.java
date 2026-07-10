package Models;

import Core.Config;
import Interfaces.IFactory;
import Interfaces.INode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Node implements INode{
    private boolean[] m_state;
    private Node m_fatherNode;


    public Node(boolean[] state, Node fatherNode) {
        m_state = state;
        m_fatherNode = fatherNode;
    }

    public boolean[] getState() {
        return m_state;
    }

    public Node getFatherNode() {
        return m_fatherNode;
    }

    //---[creating string form for printing result]---
    public String toString(){
        int boatIndex = m_state.length - 1;
        String result = "Region 1:\n\n";

        for (int i = 0; i < boatIndex; i++) {
            if (!m_state[i]) {
                result = result + "   " + Config.membersName.get(i) + "\n";
            }
        }

        result += "\n Region 2:\n\n";

        for (int i = 0; i < boatIndex; i++) {
            if (m_state[i]) {
                result = result + "   " + Config.membersName.get(i) + "\n";
            }
        }

        if(m_state[boatIndex]){
            result = result + "\n boat location ---> \t Region2";
        }
        else
            result = result + "\n boat location ---> \t Region1";

        return result;

    }
    //---[converting array to num]---
    public int toNumber() {
        int number = 0;

        for (int i = 0; i < Config.membersCount; i++) {
            if (m_state[i]) {
                number |= (1 << i);
            }
        }

        return number;
    }
    //---[bool for checking other nodes]---
    public boolean equals(INode other){
        if(Arrays.equals(other.getState(), this.getState())){
            return true;
        }
        return false;
    }



    public Node Clone() {
        return IFactory.createNode(m_state, m_fatherNode);
    }
}