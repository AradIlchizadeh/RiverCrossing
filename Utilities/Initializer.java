package Utilities;

import Interfaces.IFactory;
import Models.Node;

public class Initializer {
    public Node createStarterNode(){
        boolean[] state = new boolean[7];
        return IFactory.createNode(state, null);
    }

}
