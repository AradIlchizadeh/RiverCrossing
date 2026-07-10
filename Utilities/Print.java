package Utilities;

import Interfaces.*;
import Models.Node;

public class Print implements IPrint {

    private int transferIndex = 1;

    public void print(){

        Initializer initializer = IFactory.createInitializer();
        INodePrint starterNode = (INodePrint) initializer.createStarterNode();

        ISearchAlgorithm searchAlgorithm = IFactory.createSearchAlgorithm();
        INodePrint resultNode = (INodePrint) searchAlgorithm.search((INodeSearch) starterNode);

        if (resultNode == null) {
            System.out.println("No solution found.");
            return;
        }

        transferIndex = 1;
        showPath(resultNode);

    }

    private void show(INodePrint node){
        System.out.println("**************************************");
        System.out.println("Transfer index: " + transferIndex + '\n');
        System.out.println(node.toString() + '\n');
    }

    private void showPath(INodePrint node) {
        if (node == null){
            return;
        }

        showPath((INodePrint) node.getFatherNode());
        show(node);
        transferIndex++;

    }

    // ToDo remove unnecessary elements from the Print
}
