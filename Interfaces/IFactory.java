package Interfaces;

import Models.Node;
import Utilities.Initializer;
import Utilities.Print;
import Utilities.SearchAlgorithm;

public interface IFactory {

    public static Node createNode(boolean[] state, INode fatherNode){
        return new Node(state, fatherNode);
    }

    public static Initializer createInitializer(){
        return new Initializer();
    }

    public static SearchAlgorithm createSearchAlgorithm(){
        return new SearchAlgorithm();
    }

    public static Print createPrint(){
        return new Print();
    }

}
