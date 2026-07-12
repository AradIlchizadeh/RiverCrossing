package Core;

import Interfaces.IFactory;
import Interfaces.INode;
import Interfaces.IPrint;
import Interfaces.ISearchAlgorithm;
import Utilities.Print;

public class Manager {
    public static void manage() {
        INode starterNode = IFactory.createStarterNode();
        ISearchAlgorithm searchAlgorithm = IFactory.createSearchAlgorithm();
        INode resultNode = searchAlgorithm.search(starterNode);
        IPrint print = IFactory.createPrint();
        print.print(resultNode);
    }

}
