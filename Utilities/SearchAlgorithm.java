package Utilities;

import Interfaces.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SearchAlgorithm implements ISearchAlgorithm {

    private ArrayList<INode> unexpandedNodes;
    private ArrayList<INode> expandedNodes;
    private IRuleChecker ruleChecker;
    private IStateTransition stateTransition;
    private IDepthPolicy depthPolicy;

    public SearchAlgorithm() {
        unexpandedNodes = new ArrayList<>();
        expandedNodes = new ArrayList<>();
        ruleChecker = IFactory.createRuleChecker();
        stateTransition = IFactory.createStateTransition();
        depthPolicy = IFactory.createDepthPolicy();
    }

    public ArrayList<INode> search(INode starterNode) {

        ArrayList<INode> goals = new ArrayList<>();

        int minDepth = Integer.MAX_VALUE;
        unexpandedNodes.add(starterNode);

        while (!unexpandedNodes.isEmpty()) {
            INode currentNode = unexpandedNodes.remove(0);

            int currentDepth = depthPolicy.calculateDepth(currentNode);

            if (currentDepth > minDepth) {
                break;
            }


            if (ruleChecker.isGoal(currentNode)) {
                goals.add(currentNode);
                minDepth = currentDepth;
                continue;
            }

            if (depthPolicy.isAlreadySeenInBetterDepth(expandedNodes, currentNode)) {
                continue;
            }
            expandedNodes.add(currentNode);

            //---[generating children]---
            ArrayList<INode> children = stateTransition.generateChildren(currentNode, ruleChecker);
            //---[checking children if they were valid add them to unexpanded]---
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
}