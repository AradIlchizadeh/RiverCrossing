package Utilities;

import Interfaces.*;
import Models.Node;

public class Print implements IPrint {

    private int transferIndex = 1;

    public void print(INode resultNode) {
        transferIndex = 1;
        if (resultNode == null) {
            System.out.println("No solution found.");
            return;
        }

        showPath(resultNode);
    }

    private void show(INode node) {
        System.out.println("**************************************");
        System.out.println("Transfer index: " + transferIndex + '\n');
        System.out.println(node.toString() + '\n');
    }

    private void showPath(INode node) {
        if (node == null) {
            return;
        }

        showPath(node.getFatherNode());
        show(node);
        transferIndex++;

    }
}
