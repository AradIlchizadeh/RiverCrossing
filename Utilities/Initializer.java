package Utilities;

import Core.Config;
import Interfaces.IFactory;
import Models.Node;

public class Initializer {
    public Node createStarterNode() {
        boolean[] state = new boolean[Config.itemsCount];
        return IFactory.createNode(state, null);
    }
}
