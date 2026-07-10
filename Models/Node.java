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
        ArrayList<String> membersName = Config.membersName;
        ArrayList<String> onLeft = new ArrayList<>();
        ArrayList<String> onRight = new ArrayList<>();

        for (int i = 0; i < Config.membersCount; i++) {
            if (m_state[i]) {
                onRight.add(membersName.get(i));
            } else {
                onLeft.add(membersName.get(i));
            }
        }

        return "Left : " + onLeft + "Right: " + onRight;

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
    public boolean equals(Node other){
        if(Arrays.equals(other.getState(), this.getState())){
            return true;
        }
        return false;
    }



    public Node Clone() {
        return IFactory.createNode(m_state, m_fatherNode);
    }
}