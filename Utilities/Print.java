package Utilities;

import Models.Node;

public class Print {

    private static int count = 1;

    public static void print(){

        Initializer initializer = new Initializer();//TODO use Factory instead of New
        Node starterNode = initializer.createStarterNode();

        SearchAlgorithm searchAlgorithm = new SearchAlgorithm();//TODO use Factory instead of New
        Node resultNode = searchAlgorithm.search(starterNode);

        if (resultNode == null) {
            System.out.println("No solution found.");
            return;
        }

        count = 1;
        showPath(resultNode);

    }

    public static void show(Node node){ //TODO use interface instead of Node
        System.out.println("**************************************");
        System.out.println("Transfer index: " + count + '\n');
        System.out.println(node.toString() + '\n');
    }

    public static void showPath(Node node) { //TODO use interface instead of Node
        if (node == null){
            return;
        }

        showPath(node.getFatherNode());
        show(node);
        count++;

    }

    // ToDo remove unnecessary elements from the Print
}
