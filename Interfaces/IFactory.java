package Interfaces;

import Core.Config;
import Models.Node;
import Utilities.*;

public interface IFactory {

    public static Node createNode(boolean[] state, INode fatherNode) {
        return new Node(state, fatherNode);
    }

    public static Node createStarterNode() {
        boolean[] state = new boolean[Config.itemsCount];
        return IFactory.createNode(state, null);
    }

    public static ISearchAlgorithm createSearchAlgorithm() {
        return new SearchAlgorithm();
    }

    public static IPrint createPrint() {
        return new Print();
    }

    public static IStateTransition createStateTransition(){return new StateTransition();}

    public static IRuleChecker createRuleChecker(){return new RuleChecker();}

    public static INodeFormatter createNodeFormatter(boolean[] state){return new NodeFormatter(state);}

    public static IDepthPolicy createDepthPolicy() {
        return new DepthPolicy();
    }

}