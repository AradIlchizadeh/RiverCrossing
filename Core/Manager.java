package Core;

import Interfaces.*;
import java.util.ArrayList;

public class Manager {
    public static void manage() {
        INode starterNode = IFactory.createStarterNode();
        ISearchAlgorithm searchAlgorithm = IFactory.createSearchAlgorithm();
        IPrint print = IFactory.createPrint();

        // پیدا کردن همه مسیرها
        ArrayList<INode> allResults = searchAlgorithm.search(starterNode);

        if (allResults == null || allResults.isEmpty()) {
            System.out.println("هیچ مسیری پیدا نشد!");
            return;
        }

        // پیدا کردن کوتاه‌ترین مسیر از بین تمام نتایج
        INode bestPath = allResults.get(0);
        int minSteps = countSteps(bestPath);

        for (INode path : allResults) {
            int currentSteps = countSteps(path);
            if (currentSteps < minSteps) {
                minSteps = currentSteps;
                bestPath = path;
            }
        }

        // چاپ فقط بهترین مسیر
        print.print(bestPath);
    }

    private static int countSteps(INode node) {
        int steps = 0;
        while (node.getFatherNode() != null) {
            steps++;
            node = node.getFatherNode();
        }
        return steps;
    }
}

