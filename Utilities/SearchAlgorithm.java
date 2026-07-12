package Utilities;

import Core.Config;
import Interfaces.INode;
import Interfaces.IRuleChecker;
import Interfaces.ISearchAlgorithm;
import Interfaces.IStateTransition;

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
        ruleChecker = new RuleChecker();
        stateTransition = new StateTransition();
    }

    public INode search(INode starterNode) {
        unexpandedNodes.clear();
        expandedNodes.clear();

        unexpandedNodes.add(starterNode);
        INode target;
        while (!unexpandedNodes.isEmpty()) {

            target = unexpandedNodes.getLast();
            unexpandedNodes.removeLast();

            if (ruleChecker.isGoal(target))
                return target;

            if (!ruleChecker.isValid(target))
                continue;

            boolean isRepeatative = false;
            for (int i = 0; i < expandedNodes.size(); i++) {
                if (target.equals(expandedNodes.get(i))) {
                    isRepeatative = true;
                    break;
                }
            }

            if (!isRepeatative) {
                expandedNodes.add(target);
                unexpandedNodes.addAll(stateTransition.generateChildren(target, ruleChecker));
            }
        }

        return null;
    }
}

