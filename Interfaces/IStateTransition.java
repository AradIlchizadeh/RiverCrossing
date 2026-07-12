package Interfaces;

import java.util.ArrayList;

public interface IStateTransition {

    public ArrayList<INode> generateChildren(INode node, IRuleChecker ruleChecker);
}
