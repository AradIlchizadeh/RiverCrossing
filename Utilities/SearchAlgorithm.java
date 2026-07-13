package Utilities;

import Interfaces.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SearchAlgorithm implements ISearchAlgorithm {

    private ArrayList<INode> unexpandedNodes;
    private ArrayList<INode> expandedNodes;
    private IRuleChecker ruleChecker;
    private IStateTransition stateTransition;

    public SearchAlgorithm() {
        unexpandedNodes = new ArrayList<>();
        expandedNodes = new ArrayList<>();
        ruleChecker = IFactory.createRuleChecker();
        stateTransition = IFactory.createStateTransition();
    }

    public ArrayList<INode> search(INode starterNode) {

        ArrayList<INode> goals = new ArrayList<>();

        int minDepth = Integer.MAX_VALUE;
        unexpandedNodes.add(starterNode);

        while (!unexpandedNodes.isEmpty()) {
            INode current = unexpandedNodes.remove(0);

            int currentDepth = calculateDepth(current);

            if (currentDepth > minDepth) {
                break;
            }


            if (ruleChecker.isGoal(current)) {
                goals.add(current);
                minDepth = currentDepth;
                continue;
            }

            if (isAlreadySeenInBetterDepth(expandedNodes, current)) {
                continue;
            }
            expandedNodes.add(current);


            ArrayList<INode> children = stateTransition.generateChildren(current, ruleChecker);
            if (children != null) {
                for (INode child : children) {
                    if (ruleChecker.isValid(child)) {
                        unexpandedNodes.add(child);
                    }
                }
            }
        }
        return goals;
    }


    private int calculateDepth(INode node) {
        int depth = 0;
        while (node.getFatherNode() != null) {
            depth++;
            node = node.getFatherNode();
        }
        return depth;
    }

    private boolean isAlreadySeenInBetterDepth(ArrayList<INode> expanded, INode current) {
        for (INode seen : expanded) {

            if (current.equals(seen)) {
                //seen in less depth
                if (calculateDepth(seen) < calculateDepth(current)) {
                    return true;
                }
            }
        }
        return false;
    }
}




