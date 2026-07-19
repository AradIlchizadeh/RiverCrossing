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
        m_state = state.clone();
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
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Node other = (Node) obj;
        return Arrays.equals(this.m_state, other.m_state);
    }

}