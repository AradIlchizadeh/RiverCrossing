package Core;

import Interfaces.*;
import java.util.ArrayList;

public class Manager {
    public static void manage() {
        INode starterNode = IFactory.createStarterNode();
        ISearchAlgorithm searchAlgorithm = IFactory.createSearchAlgorithm();
        IPrint print = IFactory.createPrint();

        ArrayList<INode> allResults = searchAlgorithm.search(starterNode);

        print.print(allResults);

    }
}

