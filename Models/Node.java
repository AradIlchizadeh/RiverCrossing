package Models;

import Core.Config;
import Interfaces.IFactory;
import Interfaces.INode;
import Interfaces.INodeFormatter;

import java.util.Arrays;

public class Node implements INode {

    private boolean[] m_state;
    private INode m_fatherNode;
    private INodeFormatter m_formatter;


    public Node(boolean[] state, INode fatherNode) {
        m_state = state;
        m_fatherNode = fatherNode;
        m_formatter = IFactory.createNodeFormatter(m_state);
    }

    public boolean[] getState() {
        return m_state.clone();
    }

    public INode getFatherNode() {
        return m_fatherNode;
    }

    public INodeFormatter formatter() {
        return m_formatter;
    }

    //---[bool for checking other nodes]---
    public boolean equals(INode other) {
        if (Arrays.equals(other.getState(), this.getState())) {
            return true;
        }
        return false;
    }

}