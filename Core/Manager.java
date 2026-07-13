package Core;

import Interfaces.*;
import java.util.ArrayList;

public class Manager {
    public static void manage() {
        INode starterNode = IFactory.createStarterNode();
        ISearchAlgorithm searchAlgorithm = IFactory.createSearchAlgorithm();
        IPrint print = IFactory.createPrint();

        ArrayList<INode> allResults = searchAlgorithm.search(starterNode);

        if (allResults == null || allResults.isEmpty()) {
            System.out.println("no solution found!");
            return;
        }

        for (INode path : allResults) {
            print.print(path);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        }
        System.out.println(allResults.size());
    }
}

