package Utilities;

import Interfaces.*;
import Models.Node;

import java.util.ArrayList;

public class Print implements IPrint {

    private int transferIndex = 1;

    public void print(ArrayList<INode> allResults) {

        if (allResults == null || allResults.isEmpty()) {
            System.out.println("no solution found!");
            return;
        }

        for (INode path : allResults) {
            transferIndex = 1;
            showPath(path);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        }

        System.out.println(allResults.size());
    }

    private void show(INode node) {
        System.out.println("**************************************");
        System.out.println("Transfer index: " + transferIndex + '\n');
        System.out.println(node.formatter().toString() + '\n');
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
