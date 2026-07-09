package Interfaces;

import Models.Node;

public interface IFactory {
    public static Node createNode(boolean[] state, Node fatherNode){
        return new Node(state, fatherNode);
    }
}
