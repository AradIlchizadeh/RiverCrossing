/*package Utilities;

import Interfaces.INode;
import Interfaces.IRuleChecker;
import Interfaces.ISearchAlgorithm;
import Interfaces.IStateTransition;

import java.util.ArrayList;

public class SearchAlgorithm implements ISearchAlgorithm {

    private ArrayList<INode> unexpandedNodes;
    private IRuleChecker ruleChecker;
    private IStateTransition stateTransition;

    public SearchAlgorithm() {
        unexpandedNodes = new ArrayList<>();
        ruleChecker = new RuleChecker();
        stateTransition = new StateTransition();
    }

    public ArrayList<INode> search(INode starterNode) {
        unexpandedNodes.clear();
        ArrayList<INode> results = new ArrayList<>();

        unexpandedNodes.add(starterNode);

        while (!unexpandedNodes.isEmpty()) {

            INode target = unexpandedNodes.get(0);
            unexpandedNodes.remove(0);

            if (!ruleChecker.isValid(target)) {
                continue;
            }

            // اگر به هدف رسید، ذخیره‌اش کن
            if (ruleChecker.isGoal(target)) {
                results.add(target);
                continue; // دیگر بچه‌های goal را تولید نکن
            }

            // فقط اگر در مسیر خودش تکراری نیست، بچه‌هایش را تولید کن
            if (!isRepeatedInPath(target)) {
                unexpandedNodes.addAll(stateTransition.generateChildren(target, ruleChecker));
            }
        }

        return results;
    }

    private boolean isRepeatedInPath(INode node) {
        INode parent = node.getFatherNode();

        while (parent != null) {
            if (node.equals(parent)) {
                return true;
            }
            parent = parent.getFatherNode();
        }

        return false;
    }
}*/

/*package Utilities;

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

    public ArrayList<INode> search(INode starterNode) {
        unexpandedNodes.clear();
        expandedNodes.clear();
        ArrayList<INode> results = new ArrayList<>();
        unexpandedNodes.add(starterNode);
        INode target;
        while (!unexpandedNodes.isEmpty()) {

            target = unexpandedNodes.getFirst();
            unexpandedNodes.removeFirst();

            if (!ruleChecker.isValid(target))
                continue;

            boolean isRepeatative = false;
            for (int i = 0; i < expandedNodes.size(); i++) {
                if (target.equals(expandedNodes.get(i)) && isRepeatedInPath(target)) {
                    isRepeatative = true;
                    break;
                }
            }

            if (!isRepeatative) {
                expandedNodes.add(target);
                unexpandedNodes.addAll(stateTransition.generateChildren(target, ruleChecker));
                if (ruleChecker.isGoal(target))
                    results.add(target);

            }
        }

        return results;
    }

    private boolean isSameNodeWithPath(INode a, INode b) {
        INode currentA = a;
        INode currentB = b;

        while (currentA != null && currentB != null) {
            if (!Arrays.equals(currentA.getState(), currentB.getState())) {
                return false;
            }

            currentA = currentA.getFatherNode();
            currentB = currentB.getFatherNode();
        }

        return currentA == null && currentB == null;
    }

}*/
package Utilities;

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

    public ArrayList<INode> search(INode starterNode) {
        unexpandedNodes.clear();
        expandedNodes.clear();

        ArrayList<INode> results = new ArrayList<>();
        unexpandedNodes.add(starterNode);

        while (!unexpandedNodes.isEmpty()) {
            INode target = unexpandedNodes.getFirst();
            unexpandedNodes.removeFirst();

            if (!ruleChecker.isValid(target)) {
                continue;
            }

            boolean isRepeatative = false;
            for (int i = 0; i < expandedNodes.size(); i++) {
                if (isSameNodeWithPath(target, expandedNodes.get(i))) {
                    isRepeatative = true;
                    break;
                }
            }

            if (!isRepeatative) {
                expandedNodes.add(target);

                if (ruleChecker.isGoal(target)) {
                    results.add(target);
                }

                unexpandedNodes.addAll(stateTransition.generateChildren(target, ruleChecker));
            }
        }

        return results;
    }

    private boolean isSameNodeWithPath(INode a, INode b) {
        INode currentA = a;
        INode currentB = b;

        while (currentA != null && currentB != null) {
            if (!Arrays.equals(currentA.getState(), currentB.getState())) {
                return false;
            }

            currentA = currentA.getFatherNode();
            currentB = currentB.getFatherNode();
        }

        return currentA == null && currentB == null;
    }
}


